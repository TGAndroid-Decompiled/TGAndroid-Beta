package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ProfileActivity;
public final class gu8 implements yjf {
    public final byte a;
    public final ProfileActivity b;

    public gu8(ProfileActivity profileActivity, byte b) {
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
                vfd d = profileActivity.getMessagesController().E0().d(str);
                s8d b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (d != null) {
                    str = d.title;
                }
                if (b2 != null && iif.p(b2) != null) {
                    r = "@" + iif.p(b2);
                } else {
                    r = iif.r(b2);
                }
                j41.b0(profileActivity).L(2131623990, rf6.a0(null, null, 2131754267, str), rf6.a0(null, null, 2131754266, r), rf6.M0(2131754262, null), new l96(profileActivity, (byte) 7)).j();
                return;
            case 1:
                View view = (View) obj;
                RectF rectF2 = ProfileActivity.o7;
                if (view instanceof bse) {
                    bse bseVar = (bse) view;
                    bseVar.a.setLoading(profileActivity.x5);
                    bseVar.b.setLoading(profileActivity.x5);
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
                if (view2 instanceof xi5) {
                    ((xi5) view2).setTextColor(ave.u0(ave.F6, profileActivity.D0));
                } else if (view2 instanceof bse) {
                    ((bse) view2).updateColors();
                } else if (view2 instanceof rre) {
                    ((rre) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof iu7) {
                    ((iu7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof nz8) {
                    nz8 nz8Var = (nz8) view2;
                    lj2 lj2Var = nz8Var.r;
                    int M = pm.M(8.0f);
                    int i = ave.i6;
                    wue wueVar = nz8Var.a;
                    int q1 = ave.q1(0.1f, ave.u0(i, wueVar));
                    int q12 = ave.q1(0.22f, ave.u0(i, wueVar));
                    lj2Var.setBackground(ave.h0(M, M, M, M, q1, q12, q12));
                    lj2Var.setTextColor(ave.u0(i, wueVar));
                } else if (view2 instanceof nw8) {
                    ((nw8) view2).updateColors();
                }
                ww8 ww8Var = profileActivity.d;
                profileActivity.a.getClass();
                ww8Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF5 = ProfileActivity.o7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((q6c) obj);
                profileActivity.showDialog(new l04(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                return;
        }
    }
}
