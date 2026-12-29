package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ProfileActivity;
public final class hz8 implements ubf {
    public final byte a;
    public final ProfileActivity b;

    public hz8(ProfileActivity profileActivity, byte b) {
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
                t7d d = profileActivity.getMessagesController().E0().d(str);
                k2d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (d != null) {
                    str = d.title;
                }
                if (b2 != null && faf.p(b2) != null) {
                    r = "@" + faf.p(b2);
                } else {
                    r = faf.r(b2);
                }
                v41.b0(profileActivity).L(2131623990, fj6.a0(null, null, 2131754267, str), fj6.a0(null, null, 2131754266, r), fj6.M0(2131754262, null), new zc6(profileActivity, (byte) 7)).j();
                return;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof zie) {
                    zie zieVar = (zie) view;
                    zieVar.a.setLoading(profileActivity.x5);
                    zieVar.b.setLoading(profileActivity.x5);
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
                if (view2 instanceof bm5) {
                    ((bm5) view2).setTextColor(yle.u0(yle.F6, profileActivity.D0));
                } else if (view2 instanceof zie) {
                    ((zie) view2).updateColors();
                } else if (view2 instanceof pie) {
                    ((pie) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof qy7) {
                    ((qy7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof t49) {
                    t49 t49Var = (t49) view2;
                    xk2 xk2Var = t49Var.r;
                    int M = nm.M(8.0f);
                    int i = yle.i6;
                    ule uleVar = t49Var.a;
                    int q1 = yle.q1(0.1f, yle.u0(i, uleVar));
                    int q12 = yle.q1(0.22f, yle.u0(i, uleVar));
                    xk2Var.setBackground(yle.h0(M, M, M, M, q1, q12, q12));
                    xk2Var.setTextColor(yle.u0(i, uleVar));
                } else if (view2 instanceof y29) {
                    ((y29) view2).updateColors();
                }
                z19 z19Var = profileActivity.d;
                profileActivity.a.getClass();
                z19Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((oac) obj);
                profileActivity.showDialog(new f24(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                return;
        }
    }
}
