package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class hx8 implements glc {
    public final byte a;
    public final ProfileActivity b;

    public hx8(ProfileActivity profileActivity, byte b) {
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
                if (view instanceof qtb) {
                    qtb qtbVar = (qtb) view;
                    qtbVar.a.setLoading(profileActivity.o5);
                    qtbVar.b.setLoading(profileActivity.o5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.G2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.s7;
                if (view2 instanceof zk5) {
                    ((zk5) view2).setTextColor(nwb.w0(nwb.L6, profileActivity.A0));
                } else if (view2 instanceof qtb) {
                    ((qtb) view2).updateColors();
                } else if (view2 instanceof gtb) {
                    ((gtb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof ow7) {
                    ((ow7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof v29) {
                    v29 v29Var = (v29) view2;
                    cl2 cl2Var = v29Var.r;
                    int M = bm.M(8.0f);
                    int i = nwb.o6;
                    nz8 nz8Var = v29Var.a;
                    int r1 = nwb.r1(0.1f, nwb.w0(i, nz8Var));
                    int r12 = nwb.r1(0.22f, nwb.w0(i, nz8Var));
                    cl2Var.setBackground(nwb.i0(M, M, M, M, r1, r12, r12));
                    cl2Var.setTextColor(nwb.w0(i, nz8Var));
                } else if (view2 instanceof e19) {
                    ((e19) view2).updateColors();
                }
                d09 d09Var = profileActivity.d;
                profileActivity.a.getClass();
                d09Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new y04(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
