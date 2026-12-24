package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class tz8 implements cqc {
    public final byte a;
    public final ProfileActivity b;

    public tz8(ProfileActivity profileActivity, byte b) {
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
                RectF rectF = ProfileActivity.g7;
                if (view instanceof qxb) {
                    qxb qxbVar = (qxb) view;
                    qxbVar.a.setLoading(profileActivity.p5);
                    qxbVar.b.setLoading(profileActivity.p5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.g7;
                profileActivity.J2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.g7;
                if (view2 instanceof jm5) {
                    ((jm5) view2).setTextColor(p0c.u0(p0c.F6, profileActivity.A0));
                } else if (view2 instanceof qxb) {
                    ((qxb) view2).updateColors();
                } else if (view2 instanceof gxb) {
                    ((gxb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof iy7) {
                    ((iy7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof j59) {
                    j59 j59Var = (j59) view2;
                    ol2 ol2Var = j59Var.r;
                    int M = bm.M(8.0f);
                    int i = p0c.i6;
                    k0c k0cVar = j59Var.a;
                    int p1 = p0c.p1(0.1f, p0c.u0(i, k0cVar));
                    int p12 = p0c.p1(0.22f, p0c.u0(i, k0cVar));
                    ol2Var.setBackground(p0c.h0(M, M, M, M, p1, p12, p12));
                    ol2Var.setTextColor(p0c.u0(i, k0cVar));
                } else if (view2 instanceof n39) {
                    ((n39) view2).updateColors();
                }
                n29 n29Var = profileActivity.d;
                profileActivity.a.getClass();
                n29Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.g7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new l14(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
