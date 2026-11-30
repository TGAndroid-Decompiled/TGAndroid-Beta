package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class mr8 implements gfc {
    public final byte a;
    public final ProfileActivity b;

    public mr8(ProfileActivity profileActivity, byte b) {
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
                if (view instanceof rnb) {
                    rnb rnbVar = (rnb) view;
                    rnbVar.a.setLoading(profileActivity.o5);
                    rnbVar.b.setLoading(profileActivity.o5);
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
                if (view2 instanceof kg5) {
                    ((kg5) view2).setTextColor(pqb.v0(pqb.L6, profileActivity.A0));
                } else if (view2 instanceof rnb) {
                    ((rnb) view2).updateColors();
                } else if (view2 instanceof hnb) {
                    ((hnb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof pq7) {
                    ((pq7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof rw8) {
                    rw8 rw8Var = (rw8) view2;
                    mj2 mj2Var = rw8Var.r;
                    int M = gl.M(8.0f);
                    int i = pqb.o6;
                    kqb kqbVar = rw8Var.a;
                    int p1 = pqb.p1(0.1f, pqb.v0(i, kqbVar));
                    int p12 = pqb.p1(0.22f, pqb.v0(i, kqbVar));
                    mj2Var.setBackground(pqb.i0(M, M, M, M, p1, p12, p12));
                    mj2Var.setTextColor(pqb.v0(i, kqbVar));
                } else if (view2 instanceof av8) {
                    ((av8) view2).updateColors();
                }
                cu8 cu8Var = profileActivity.d;
                profileActivity.a.getClass();
                cu8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new uy3(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
