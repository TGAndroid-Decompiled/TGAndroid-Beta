package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ProfileActivity;
public final class px8 implements d8f {
    public final byte a;
    public final ProfileActivity b;

    public px8(ProfileActivity profileActivity, byte b) {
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
                z4d d = profileActivity.getMessagesController().E0().d(str);
                qzc b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (d != null) {
                    str = d.title;
                }
                if (b2 != null && n6f.p(b2) != null) {
                    r = "@" + n6f.p(b2);
                } else {
                    r = n6f.r(b2);
                }
                u41.b0(profileActivity).L(2131623990, ki6.a0(null, null, 2131754267, str), ki6.a0(null, null, 2131754266, r), ki6.M0(2131754262, null), new vc6(profileActivity, (byte) 7)).j();
                return;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof dge) {
                    dge dgeVar = (dge) view;
                    dgeVar.a.setLoading(profileActivity.x5);
                    dgeVar.b.setLoading(profileActivity.x5);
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
                if (view2 instanceof zl5) {
                    ((zl5) view2).setTextColor(aje.u0(aje.F6, profileActivity.D0));
                } else if (view2 instanceof dge) {
                    ((dge) view2).updateColors();
                } else if (view2 instanceof tfe) {
                    ((tfe) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof kx7) {
                    ((kx7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof b39) {
                    b39 b39Var = (b39) view2;
                    wk2 wk2Var = b39Var.r;
                    int M = nm.M(8.0f);
                    int i = aje.i6;
                    wie wieVar = b39Var.a;
                    int q1 = aje.q1(0.1f, aje.u0(i, wieVar));
                    int q12 = aje.q1(0.22f, aje.u0(i, wieVar));
                    wk2Var.setBackground(aje.h0(M, M, M, M, q1, q12, q12));
                    wk2Var.setTextColor(aje.u0(i, wieVar));
                } else if (view2 instanceof h19) {
                    ((h19) view2).updateColors();
                }
                i09 i09Var = profileActivity.d;
                profileActivity.a.getClass();
                i09Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((x7c) obj);
                profileActivity.showDialog(new e24(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                return;
        }
    }
}
