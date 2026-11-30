package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class vs8 implements ngc {
    public final byte a;
    public final ProfileActivity b;

    public vs8(ProfileActivity profileActivity, byte b) {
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
                if (view instanceof zob) {
                    zob zobVar = (zob) view;
                    zobVar.a.setLoading(profileActivity.o5);
                    zobVar.b.setLoading(profileActivity.o5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.v2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.Z6;
                if (view2 instanceof oh5) {
                    ((oh5) view2).setTextColor(xrb.v0(xrb.L6, profileActivity.A0));
                } else if (view2 instanceof zob) {
                    ((zob) view2).updateColors();
                } else if (view2 instanceof pob) {
                    ((pob) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof wr7) {
                    ((wr7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof ay8) {
                    ay8 ay8Var = (ay8) view2;
                    nj2 nj2Var = ay8Var.r;
                    int M = hl.M(8.0f);
                    int i = xrb.o6;
                    trb trbVar = ay8Var.a;
                    int p1 = xrb.p1(0.1f, xrb.v0(i, trbVar));
                    int p12 = xrb.p1(0.22f, xrb.v0(i, trbVar));
                    nj2Var.setBackground(xrb.i0(M, M, M, M, p1, p12, p12));
                    nj2Var.setTextColor(xrb.v0(i, trbVar));
                } else if (view2 instanceof jw8) {
                    ((jw8) view2).updateColors();
                }
                lv8 lv8Var = profileActivity.d;
                profileActivity.a.getClass();
                lv8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new xy3(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
