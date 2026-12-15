package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ey8 implements cnc {
    public final byte a;
    public final ProfileActivity b;

    public ey8(ProfileActivity profileActivity, byte b) {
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
                RectF rectF = ProfileActivity.s7;
                if (view instanceof kvb) {
                    kvb kvbVar = (kvb) view;
                    kvbVar.a.setLoading(profileActivity.o5);
                    kvbVar.b.setLoading(profileActivity.o5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.H2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.s7;
                if (view2 instanceof yl5) {
                    ((yl5) view2).setTextColor(gyb.u0(gyb.F6, profileActivity.A0));
                } else if (view2 instanceof kvb) {
                    ((kvb) view2).updateColors();
                } else if (view2 instanceof avb) {
                    ((avb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof fx7) {
                    ((fx7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof t39) {
                    t39 t39Var = (t39) view2;
                    ol2 ol2Var = t39Var.r;
                    int M = bm.M(8.0f);
                    int i = gyb.i6;
                    n09 n09Var = t39Var.a;
                    int p1 = gyb.p1(0.1f, gyb.u0(i, n09Var));
                    int p12 = gyb.p1(0.22f, gyb.u0(i, n09Var));
                    ol2Var.setBackground(gyb.g0(M, M, M, M, p1, p12, p12));
                    ol2Var.setTextColor(gyb.u0(i, n09Var));
                } else if (view2 instanceof c29) {
                    ((c29) view2).updateColors();
                }
                b19 b19Var = profileActivity.d;
                profileActivity.a.getClass();
                b19Var.d(RecyclerView.T(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new m14(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
