package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ProfileActivity;
public final class tr8 implements rfc {
    public final byte a;
    public final ProfileActivity b;

    public tr8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void a(Object obj) {
        String r;
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                RectF rectF = ProfileActivity.e7;
                TL_agent.agentProvider d = profileActivity.getMessagesController().D0().d(str);
                TLRPC.User Y1 = profileActivity.getMessagesController().Y1(Long.valueOf(profileActivity.e1));
                if (d != null) {
                    str = d.title;
                }
                if (Y1 != null && nec.p(Y1) != null) {
                    r = "@" + nec.p(Y1);
                } else {
                    r = nec.r(Y1);
                }
                d41.b0(profileActivity).L(2131623990, nd6.a0(null, null, 2131754275, str), nd6.a0(null, null, 2131754274, r), nd6.M0(2131754270, null), new w76(profileActivity, (byte) 14)).j();
                return;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.e7;
                if (view instanceof dob) {
                    dob dobVar = (dob) view;
                    dobVar.a.setLoading(profileActivity.t5);
                    dobVar.b.setLoading(profileActivity.t5);
                    return;
                }
                return;
            case 2:
                RectF rectF3 = ProfileActivity.e7;
                profileActivity.y2((Boolean) obj);
                return;
            case 3:
                View view2 = (View) obj;
                RectF rectF4 = ProfileActivity.e7;
                if (view2 instanceof fh5) {
                    ((fh5) view2).setTextColor(brb.v0(brb.L6, profileActivity.A0));
                } else if (view2 instanceof dob) {
                    ((dob) view2).updateColors();
                } else if (view2 instanceof tnb) {
                    ((tnb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof zq7) {
                    ((zq7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof bx8) {
                    bx8 bx8Var = (bx8) view2;
                    lk2 lk2Var = bx8Var.r;
                    int L = hm.L(8.0f);
                    int i = brb.o6;
                    wqb wqbVar = bx8Var.a;
                    int p1 = brb.p1(0.1f, brb.v0(i, wqbVar));
                    int p12 = brb.p1(0.22f, brb.v0(i, wqbVar));
                    lk2Var.setBackground(brb.i0(L, L, L, L, p1, p12, p12));
                    lk2Var.setTextColor(brb.v0(i, wqbVar));
                } else if (view2 instanceof jv8) {
                    ((jv8) view2).updateColors();
                }
                lu8 lu8Var = profileActivity.d;
                profileActivity.a.getClass();
                lu8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF5 = ProfileActivity.e7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new qz3(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
