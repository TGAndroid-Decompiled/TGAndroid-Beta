package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class io1 implements mp8, ul3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public io1(hw1 hw1Var, boolean z, ca7 ca7Var, int i) {
        this.c = hw1Var;
        this.a = z;
        this.d = ca7Var;
        this.b = i;
    }

    @Override
    public final boolean F() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        hw1 hw1Var = (hw1) this.c;
        ca7 ca7Var = (ca7) this.d;
        if (this.a) {
            TLRPC.TL_messages_appendTodoList tL_messages_appendTodoList = new TLRPC.TL_messages_appendTodoList();
            tL_messages_appendTodoList.peer = hw1Var.getMessagesController().j1(ca7.B0(ca7Var.k));
            tL_messages_appendTodoList.msg_id = ca7Var.f1();
            if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    i = this.b;
                    if (i2 >= i) {
                        break;
                    }
                    i3 = Math.max(i3, tL_messageMediaToDo.todo.list.get(i2).id);
                    i2++;
                }
                while (i < tL_messageMediaToDo.todo.list.size()) {
                    TLRPC.TodoItem todoItem = tL_messageMediaToDo.todo.list.get(i);
                    if (todoItem.id <= i3) {
                        todoItem.id = i3 + 1;
                    }
                    tL_messages_appendTodoList.list.add(todoItem);
                    i3 = Math.max(i3, todoItem.id);
                    i++;
                }
                TLRPC.MessageMedia messageMedia2 = ca7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            ca7Var.k.media = messageMedia;
            hw1Var.getConnectionsManager().sendRequest(tL_messages_appendTodoList, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = ca7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        ca7Var.k.media = messageMedia;
        hw1Var.getSendMessagesHelper().s(ca7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.D1;
        long j = ((yk7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (fi3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (fi3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!li7.s1(i3).C(bundle, am3Var, null, null)) {
            return true;
        }
        ru7.f(i3).k(ru7.s, new Object[0]);
        rx6.d0(i3).U1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        iq5 N = launchActivity.N();
        ((ActionBarLayout) N).T(new hw1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean u(am3 am3Var) {
        return false;
    }

    public io1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
