package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class ho1 implements mq8, hm3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public ho1(gw1 gw1Var, boolean z, xa7 xa7Var, int i) {
        this.c = gw1Var;
        this.a = z;
        this.d = xa7Var;
        this.b = i;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        gw1 gw1Var = (gw1) this.c;
        xa7 xa7Var = (xa7) this.d;
        if (this.a) {
            TLRPC.TL_messages_appendTodoList tL_messages_appendTodoList = new TLRPC.TL_messages_appendTodoList();
            tL_messages_appendTodoList.peer = gw1Var.getMessagesController().j1(xa7.B0(xa7Var.k));
            tL_messages_appendTodoList.msg_id = xa7Var.f1();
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
                TLRPC.MessageMedia messageMedia2 = xa7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            xa7Var.k.media = messageMedia;
            gw1Var.getConnectionsManager().sendRequest(tL_messages_appendTodoList, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = xa7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        xa7Var.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(xa7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.D1;
        long j = ((vl7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (ri3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (ri3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!ij7.s1(i3).C(bundle, nm3Var, null, null)) {
            return true;
        }
        ov7.f(i3).k(ov7.s, new Object[0]);
        my6.d0(i3).U1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        dr5 N = launchActivity.N();
        ((ActionBarLayout) N).T(new gw1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    public ho1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
