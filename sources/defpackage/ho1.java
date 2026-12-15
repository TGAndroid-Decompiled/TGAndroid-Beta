package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class ho1 implements qq8, im3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public ho1(gw1 gw1Var, boolean z, bb7 bb7Var, int i) {
        this.c = gw1Var;
        this.a = z;
        this.d = bb7Var;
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
        bb7 bb7Var = (bb7) this.d;
        if (this.a) {
            TLRPC.TL_messages_appendTodoList tL_messages_appendTodoList = new TLRPC.TL_messages_appendTodoList();
            tL_messages_appendTodoList.peer = gw1Var.getMessagesController().j1(bb7.B0(bb7Var.k));
            tL_messages_appendTodoList.msg_id = bb7Var.f1();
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
                TLRPC.MessageMedia messageMedia2 = bb7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            bb7Var.k.media = messageMedia;
            gw1Var.getConnectionsManager().sendRequest(tL_messages_appendTodoList, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = bb7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        bb7Var.k.media = messageMedia;
        gw1Var.getSendMessagesHelper().s(bb7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.D1;
        long j = ((zl7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (si3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (si3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!mj7.s1(i3).C(bundle, om3Var, null, null)) {
            return true;
        }
        sv7.f(i3).k(sv7.s, new Object[0]);
        qy6.d0(i3).U1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        gr5 N = launchActivity.N();
        ((ActionBarLayout) N).T(new gw1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }

    public ho1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
