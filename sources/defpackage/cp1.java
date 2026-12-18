package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class cp1 implements jx8, vo3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public cp1(zw1 zw1Var, boolean z, ug7 ug7Var, int i) {
        this.c = zw1Var;
        this.a = z;
        this.d = ug7Var;
        this.b = i;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        zw1 zw1Var = (zw1) this.c;
        ug7 ug7Var = (ug7) this.d;
        if (this.a) {
            TLRPC.TL_messages_appendTodoList tL_messages_appendTodoList = new TLRPC.TL_messages_appendTodoList();
            tL_messages_appendTodoList.peer = zw1Var.getMessagesController().j1(ug7.B0(ug7Var.k));
            tL_messages_appendTodoList.msg_id = ug7Var.f1();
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
                TLRPC.MessageMedia messageMedia2 = ug7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            ug7Var.k.media = messageMedia;
            zw1Var.getConnectionsManager().sendRequest(tL_messages_appendTodoList, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = ug7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        ug7Var.k.media = messageMedia;
        zw1Var.getSendMessagesHelper().s(ug7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.G1;
        long j = ((rr7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (gl3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (gl3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!ep7.s1(i3).C(bundle, bp3Var, null, null)) {
            return true;
        }
        v18.f(i3).k(v18.s, new Object[0]);
        l47.d0(i3).U1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        aw5 N = launchActivity.N();
        ((ActionBarLayout) N).T(new zw1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public cp1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
