package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class cy8 implements zmc {
    public final byte a;
    public final ProfileActivity b;

    public cy8(ProfileActivity profileActivity, byte b) {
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
                if (view instanceof ivb) {
                    ivb ivbVar = (ivb) view;
                    ivbVar.a.setLoading(profileActivity.o5);
                    ivbVar.b.setLoading(profileActivity.o5);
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
                if (view2 instanceof wl5) {
                    ((wl5) view2).setTextColor(eyb.u0(eyb.F6, profileActivity.A0));
                } else if (view2 instanceof ivb) {
                    ((ivb) view2).updateColors();
                } else if (view2 instanceof yub) {
                    ((yub) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof dx7) {
                    ((dx7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof r39) {
                    r39 r39Var = (r39) view2;
                    ol2 ol2Var = r39Var.r;
                    int M = bm.M(8.0f);
                    int i = eyb.i6;
                    l09 l09Var = r39Var.a;
                    int p1 = eyb.p1(0.1f, eyb.u0(i, l09Var));
                    int p12 = eyb.p1(0.22f, eyb.u0(i, l09Var));
                    ol2Var.setBackground(eyb.g0(M, M, M, M, p1, p12, p12));
                    ol2Var.setTextColor(eyb.u0(i, l09Var));
                } else if (view2 instanceof a29) {
                    ((a29) view2).updateColors();
                }
                z09 z09Var = profileActivity.d;
                profileActivity.a.getClass();
                z09Var.d(RecyclerView.T(view2));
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
