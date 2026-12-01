package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class vt8 implements phc {
    public final byte a;
    public final ProfileActivity b;

    public vt8(ProfileActivity profileActivity, byte b) {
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
                if (view instanceof cqb) {
                    cqb cqbVar = (cqb) view;
                    cqbVar.a.setLoading(profileActivity.o5);
                    cqbVar.b.setLoading(profileActivity.o5);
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
                if (view2 instanceof li5) {
                    ((li5) view2).setTextColor(zsb.v0(zsb.L6, profileActivity.A0));
                } else if (view2 instanceof cqb) {
                    ((cqb) view2).updateColors();
                } else if (view2 instanceof spb) {
                    ((spb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof ws7) {
                    ((ws7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof az8) {
                    az8 az8Var = (az8) view2;
                    gk2 gk2Var = az8Var.r;
                    int M = gl.M(8.0f);
                    int i = zsb.o6;
                    vsb vsbVar = az8Var.a;
                    int p1 = zsb.p1(0.1f, zsb.v0(i, vsbVar));
                    int p12 = zsb.p1(0.22f, zsb.v0(i, vsbVar));
                    gk2Var.setBackground(zsb.i0(M, M, M, M, p1, p12, p12));
                    gk2Var.setTextColor(zsb.v0(i, vsbVar));
                } else if (view2 instanceof jx8) {
                    ((jx8) view2).updateColors();
                }
                lw8 lw8Var = profileActivity.d;
                profileActivity.a.getClass();
                lw8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new tz3(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
