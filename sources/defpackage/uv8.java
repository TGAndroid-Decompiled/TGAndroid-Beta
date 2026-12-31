package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class uv8 extends q5a {
    public final h5a[] i2;
    public final ProfileActivity j2;

    public uv8(ProfileActivity profileActivity, ProfileActivity profileActivity2, Activity activity, Integer num, int i, wue wueVar, int i2, h5a[] h5aVarArr) {
        super(profileActivity2, activity, true, num, i, true, wueVar, i2);
        this.j2 = profileActivity;
        this.i2 = h5aVarArr;
    }

    @Override
    public final boolean E(nxc nxcVar) {
        int i;
        if (nxcVar != null) {
            i = ((e) this.j2).currentAccount;
            if (l0b.v(i, false).k(nxcVar.id) != null && gg7.g1().getInt("statusgiftpage", 0) < 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final long getDialogId() {
        return this.j2.a();
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        rwb rwbVar;
        Long l2;
        long j;
        boolean z;
        int i;
        int i2;
        int i3;
        h5a[] h5aVarArr = this.i2;
        ProfileActivity profileActivity = this.j2;
        if (nxcVar != null) {
            i = ((e) profileActivity).currentAccount;
            etc k = l0b.v(i, false).k(nxcVar.id);
            if (k != null && gg7.g1().getInt("statusgiftpage", 0) < 2) {
                gg7.g1().edit().putInt("statusgiftpage", gg7.g1().getInt("statusgiftpage", 0) + 1).apply();
                Context context = getContext();
                i2 = ((e) profileActivity).currentAccount;
                i3 = ((e) profileActivity).currentAccount;
                zxa zxaVar = new zxa(context, i2, zhf.h(i3).e(), profileActivity.D0, null);
                zxaVar.n2(k, null);
                zxaVar.u2();
                zxaVar.show();
                h5a h5aVar = h5aVarArr[0];
                if (h5aVar != null) {
                    profileActivity.f6 = null;
                    h5aVar.dismiss();
                    return;
                }
                return;
            }
            ?? tLObject = new TLObject();
            tLObject.collectible_id = nxcVar.id;
            rwbVar = tLObject;
            if (num != null) {
                tLObject.flags |= 1;
                tLObject.until = num.intValue();
                rwbVar = tLObject;
            }
        } else if (l == null) {
            rwbVar = new TLObject();
        } else {
            ?? tLObject2 = new TLObject();
            tLObject2.document_id = l.longValue();
            rwbVar = tLObject2;
            if (num != null) {
                tLObject2.flags |= 1;
                tLObject2.until = num.intValue();
                rwbVar = tLObject2;
            }
        }
        rwb rwbVar2 = rwbVar;
        if (nxcVar != null) {
            l2 = Long.valueOf(nxcVar.id);
        } else {
            l2 = null;
        }
        profileActivity.I = l2;
        gg7 messagesController = profileActivity.getMessagesController();
        iqb iqbVar = profileActivity.I2;
        if (iqbVar == null) {
            j = 0;
        } else {
            j = -iqbVar.id;
        }
        messagesController.z5(j, rwbVar2, nxcVar, null);
        cn cnVar = profileActivity.J;
        if (cnVar != null) {
            if (l == null) {
                if (profileActivity.I2 == null) {
                    cnVar.g(profileActivity.w2(), true);
                } else {
                    cnVar.g(null, true);
                }
            } else {
                cnVar.j(l.longValue(), true);
            }
            cn cnVar2 = profileActivity.J;
            if (nxcVar != null) {
                z = true;
            } else {
                z = false;
            }
            cnVar2.m(z, true);
        }
        if (l != null) {
            ?? r0 = profileActivity.h0;
            ?? obj = new Object();
            long longValue = l.longValue();
            obj.g = longValue;
            obj.h = longValue;
            r0.a(obj);
        }
        profileActivity.j4();
        profileActivity.l4();
        h5a h5aVar2 = h5aVarArr[0];
        if (h5aVar2 != null) {
            profileActivity.f6 = null;
            h5aVar2.dismiss();
        }
    }
}
