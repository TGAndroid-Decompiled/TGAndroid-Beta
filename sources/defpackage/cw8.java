package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class cw8 implements mkc {
    public final byte a;
    public final ProfileActivity b;

    public cw8(ProfileActivity profileActivity, byte b) {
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
                if (view instanceof usb) {
                    usb usbVar = (usb) view;
                    usbVar.a.setLoading(profileActivity.o5);
                    usbVar.b.setLoading(profileActivity.o5);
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
                if (view2 instanceof vj5) {
                    ((vj5) view2).setTextColor(svb.w0(svb.L6, profileActivity.A0));
                } else if (view2 instanceof usb) {
                    ((usb) view2).updateColors();
                } else if (view2 instanceof ksb) {
                    ((ksb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof jv7) {
                    ((jv7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof m19) {
                    m19 m19Var = (m19) view2;
                    yk2 yk2Var = m19Var.r;
                    int M = ul.M(8.0f);
                    int i = svb.o6;
                    hy8 hy8Var = m19Var.a;
                    int r1 = svb.r1(0.1f, svb.w0(i, hy8Var));
                    int r12 = svb.r1(0.22f, svb.w0(i, hy8Var));
                    yk2Var.setBackground(svb.i0(M, M, M, M, r1, r12, r12));
                    yk2Var.setTextColor(svb.w0(i, hy8Var));
                } else if (view2 instanceof wz8) {
                    ((wz8) view2).updateColors();
                }
                vy8 vy8Var = profileActivity.d;
                profileActivity.a.getClass();
                vy8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new t04(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
