package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.Wallet.c;
public final class ai2 implements rvc {
    public final byte a;
    public final Object b;
    public final Object c;

    public ai2(c cVar, String str, yvc yvcVar) {
        this.a = (byte) 15;
        this.b = str;
        this.c = yvcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        mk8 mk8Var = (mk8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        xk6 xk6Var = mk8Var.c0;
        int i = mk8Var.R;
        boolean z2 = false;
        mk8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = mk8Var.S;
        if (inputGroupCall != null && inputGroupCall.id == getgroupcallstars.call.id) {
            if (groupcallstars != null) {
                ep7.s1(i).k4(groupcallstars.users, false);
                ep7.s1(i).d4(groupcallstars.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= groupcallstars.top_donors.size()) {
                        break;
                    } else if (groupcallstars.top_donors.get(i2).my) {
                        if (groupcallstars.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = groupcallstars.total_stars;
                if (j != mk8Var.U || mk8Var.W != z) {
                    z2 = true;
                }
                mk8Var.U = j;
                mk8Var.a0 = groupcallstars.top_donors;
                mk8Var.W = z;
                if (z2) {
                    mk8Var.i();
                }
                mk8Var.s();
            }
            if (mk8Var.isAttachedToWindow()) {
                cm.r(xk6Var);
                cm.g3(xk6Var, 5000L);
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        ep7 ep7Var = (ep7) this.b;
        es2 es2Var = (es2) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (updates != null) {
            ArrayList<TLRPC.Update> arrayList = updates.updates;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    TLRPC.Update update = arrayList.get(i2);
                    i2++;
                    TLRPC.Update update2 = update;
                    if (update2 instanceof TL_update.TL_updateNewMessage) {
                        TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                        if (messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                            i = 2;
                            break;
                        } else if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                            i = 1;
                            break;
                        }
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            ep7Var.Z3(updates, false);
            cm.f3(new fj4(ep7Var, es2Var, i, (byte) 10));
        } else if (es2Var != null) {
            cm.f3(new kg7(es2Var, tL_error, (byte) 20));
        }
    }

    @Override
    public final void a(java.lang.Object r23, java.lang.Object r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai2.a(java.lang.Object, java.lang.Object):void");
    }

    public ai2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
