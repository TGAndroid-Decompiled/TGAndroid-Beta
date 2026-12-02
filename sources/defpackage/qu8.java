package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class qu8 implements qic {
    public final byte a;
    public final ProfileActivity b;

    public qu8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                View view = (View) obj;
                RectF rectF = ProfileActivity.Z6;
                if (view instanceof arb) {
                    arb arbVar = (arb) view;
                    arbVar.a.setLoading(profileActivity.o5);
                    arbVar.b.setLoading(profileActivity.o5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.w2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.Z6;
                if (view2 instanceof gj5) {
                    ((gj5) view2).setTextColor(xtb.v0(xtb.L6, profileActivity.A0));
                } else if (view2 instanceof arb) {
                    ((arb) view2).updateColors();
                } else if (view2 instanceof qqb) {
                    ((qqb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof qt7) {
                    ((qt7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof vz8) {
                    vz8 vz8Var = (vz8) view2;
                    tk2 tk2Var = vz8Var.r;
                    int M = ol.M(8.0f);
                    int i = xtb.o6;
                    stb stbVar = vz8Var.a;
                    int p1 = xtb.p1(0.1f, xtb.v0(i, stbVar));
                    int p12 = xtb.p1(0.22f, xtb.v0(i, stbVar));
                    tk2Var.setBackground(xtb.i0(M, M, M, M, p1, p12, p12));
                    tk2Var.setTextColor(xtb.v0(i, stbVar));
                } else if (view2 instanceof ey8) {
                    ((ey8) view2).updateColors();
                }
                gx8 gx8Var = profileActivity.d;
                profileActivity.a.getClass();
                gx8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new o04(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
