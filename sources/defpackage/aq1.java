package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_appendTodoList;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class aq1 implements wy8, aq3 {
    public final boolean a;
    public final int b;
    public final Object c;
    public final Object d;

    public aq1(yx1 yx1Var, boolean z, fi7 fi7Var, int i) {
        this.c = yx1Var;
        this.a = z;
        this.d = fi7Var;
        this.b = i;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        yx1 yx1Var = (yx1) this.c;
        fi7 fi7Var = (fi7) this.d;
        if (this.a) {
            TLMethod_messages_appendTodoList tLMethod_messages_appendTodoList = new TLMethod_messages_appendTodoList();
            tLMethod_messages_appendTodoList.peer = yx1Var.getMessagesController().m1(fi7.E0(fi7Var.k));
            tLMethod_messages_appendTodoList.msg_id = fi7Var.i1();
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
                    tLMethod_messages_appendTodoList.list.add(todoItem);
                    i3 = Math.max(i3, todoItem.id);
                    i++;
                }
                TLRPC.MessageMedia messageMedia2 = fi7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            fi7Var.k.media = messageMedia;
            yx1Var.getConnectionsManager().sendRequest(tLMethod_messages_appendTodoList, null);
            return;
        }
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.MessageMedia messageMedia3 = fi7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        fi7Var.k.media = messageMedia;
        yx1Var.getSendMessagesHelper().s(fi7Var, null, null, null, null, null, null, null, false, false, null);
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.J1;
        long j = ((dt7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (km3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (km3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!pq7.v1(i3).C(bundle, gq3Var, null, null)) {
            return true;
        }
        j38.f(i3).k(j38.s, new Object[0]);
        x57.e0(i3).V1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        hx5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new yx1(bundle), true, false);
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    public aq1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
