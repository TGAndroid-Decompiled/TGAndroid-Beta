package defpackage;

import android.provider.Settings;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
public final class t62 extends c72 {
    public final boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public t62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.L0();
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.S1.size());
    }

    @Override
    public final void F() {
        s62 s62Var = this.c.Q;
        int childCount = s62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = s62Var.getChildAt(i);
            if (childAt instanceof li8) {
                li8 li8Var = (li8) childAt;
                li8Var.a.getImageReceiver().t0(true, true);
                li8Var.k(true);
            }
        }
    }

    @Override
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.d.W0) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        u22 u22Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.R1;
        if (!arrayList.isEmpty() && !u22Var.W0) {
            if (fscVar != null && i >= 0 && i < arrayList.size()) {
                ((xv6) arrayList.get(i)).s = fscVar;
            }
            e eVar = u22Var.k1;
            if (!(eVar instanceof zv1) || !((zv1) eVar).z()) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    xv6 xv6Var = (xv6) ChatAttachAlertPhotoLayout.R1.get(i4);
                    if (xv6Var.x <= 0) {
                        bm.e(xv6Var.I);
                    }
                }
            }
            u22Var.C();
            PhotoViewer.s0();
            PhotoViewer.s0().P = false;
            PhotoViewer.s0().v2 = false;
            dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + ChatAttachAlertPhotoLayout.S1.size(), new n62(this, z2, z, i2));
        }
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        this.c.J0();
    }

    @Override
    public final boolean h() {
        if (this.c.d.W2 != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
    }

    @Override
    public final iu5 k(int i) {
        return null;
    }

    @Override
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.B0;
        chatAttachAlertPhotoLayout.F0 = false;
        if (ChatAttachAlertPhotoLayout.Q1) {
            u22 u22Var = chatAttachAlertPhotoLayout.d;
            u22Var.d3.E0(0, true, true, 0, 0, 0L, u22Var.w0(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.n0) {
            chatAttachAlertPhotoLayout.G0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.K.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.a1(false);
    }

    @Override
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.n0 && chatAttachAlertPhotoLayout.e0 != null) {
            bm.h3(new ep1(this, (byte) 25), 1000L);
            chatAttachAlertPhotoLayout.x0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.N0 = 0.0f;
            chatAttachAlertPhotoLayout.e0.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.e0.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.F0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.R1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    xv6 xv6Var = (xv6) ChatAttachAlertPhotoLayout.R1.get(i);
                    new File(xv6Var.I).delete();
                    if (xv6Var.h != null) {
                        new File(xv6Var.h).delete();
                    }
                    if (xv6Var.c != null) {
                        new File(xv6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.R1.clear();
                ChatAttachAlertPhotoLayout.T1.clear();
                ChatAttachAlertPhotoLayout.S1.clear();
                chatAttachAlertPhotoLayout.B0.setVisibility(4);
                chatAttachAlertPhotoLayout.K.setVisibility(8);
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                chatAttachAlertPhotoLayout.d.m1(0);
            }
        }
        return true;
    }

    @Override
    public final boolean y() {
        u22 u22Var = this.c.d;
        if (!u22Var.G0 && !u22Var.I0) {
            return true;
        }
        return false;
    }
}
