package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.ui.ProfileActivity;
public final class d69 implements qhe {
    public final byte a;
    public final ProfileActivity b;

    public d69(ProfileActivity profileActivity, byte b) {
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
                RectF rectF = ProfileActivity.o7;
                TL_agent.agentProvider d = profileActivity.getMessagesController().E0().d(str);
                TLRPC.User b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (d != null) {
                    str = d.title;
                }
                if (b2 != null && zfe.p(b2) != null) {
                    r = "@" + zfe.p(b2);
                } else {
                    r = zfe.r(b2);
                }
                x51.b0(profileActivity).L(2131623990, qo6.a0(null, null, 2131754267, str), qo6.a0(null, null, 2131754266, r), qo6.M0(2131754262, null), new zi6(profileActivity, (byte) 7)).j();
                return;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof rod) {
                    rod rodVar = (rod) view;
                    rodVar.a.setLoading(profileActivity.x5);
                    rodVar.b.setLoading(profileActivity.x5);
                    return;
                }
                return;
            case 2:
                RectF rectF3 = ProfileActivity.o7;
                profileActivity.S2((Boolean) obj);
                return;
            case 3:
                View view2 = (View) obj;
                RectF rectF4 = ProfileActivity.o7;
                if (view2 instanceof or5) {
                    ((or5) view2).setTextColor(ord.u0(ord.F6, profileActivity.D0));
                } else if (view2 instanceof rod) {
                    ((rod) view2).updateColors();
                } else if (view2 instanceof hod) {
                    ((hod) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof p48) {
                    ((p48) view2).getCheckBox().invalidate();
                } else if (view2 instanceof wb9) {
                    wb9 wb9Var = (wb9) view2;
                    mn2 mn2Var = wb9Var.r;
                    int M = an.M(8.0f);
                    int i = ord.i6;
                    krd krdVar = wb9Var.a;
                    int q1 = ord.q1(0.1f, ord.u0(i, krdVar));
                    int q12 = ord.q1(0.22f, ord.u0(i, krdVar));
                    mn2Var.setBackground(ord.h0(M, M, M, M, q1, q12, q12));
                    mn2Var.setTextColor(ord.u0(i, krdVar));
                } else if (view2 instanceof ba9) {
                    ((ba9) view2).updateColors();
                }
                b99 b99Var = profileActivity.d;
                profileActivity.a.getClass();
                b99Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new i54(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                return;
        }
    }
}
