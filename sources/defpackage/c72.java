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
public final class c72 extends k72 {
    public final boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public c72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.F0();
        chatAttachAlertPhotoLayout.P(ChatAttachAlertPhotoLayout.L1.size());
    }

    @Override
    public final void F() {
        b72 b72Var = this.c.Q;
        int childCount = b72Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = b72Var.getChildAt(i);
            if (childAt instanceof xf8) {
                xf8 xf8Var = (xf8) childAt;
                xf8Var.a.getImageReceiver().v0(true, true);
                xf8Var.h(true);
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
    public final void L(int i, gnc gncVar, boolean z, int i2, int i3, boolean z2) {
        f32 f32Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
        if (!arrayList.isEmpty() && !f32Var.W0) {
            if (gncVar != null && i >= 0 && i < arrayList.size()) {
                ((hu6) arrayList.get(i)).s = gncVar;
            }
            e eVar = f32Var.k1;
            if (!(eVar instanceof kw1) || !((kw1) eVar).z()) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    hu6 hu6Var = (hu6) ChatAttachAlertPhotoLayout.K1.get(i4);
                    if (hu6Var.x <= 0) {
                        bm.e(hu6Var.I);
                    }
                }
            }
            f32Var.C();
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + ChatAttachAlertPhotoLayout.L1.size(), new w62(this, z2, z, i2));
        }
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.J1;
        this.c.D0();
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
        boolean z = ChatAttachAlertPhotoLayout.J1;
    }

    @Override
    public final zs5 k(int i) {
        return null;
    }

    @Override
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.B0;
        chatAttachAlertPhotoLayout.F0 = false;
        if (ChatAttachAlertPhotoLayout.J1) {
            f32 f32Var = chatAttachAlertPhotoLayout.d;
            f32Var.d3.x0(0, true, true, 0, 0, 0L, f32Var.w0(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.n0) {
            chatAttachAlertPhotoLayout.A0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.K.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.R0(false);
    }

    @Override
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.n0 && chatAttachAlertPhotoLayout.e0 != null) {
            bm.g3(new wj1(this, (byte) 27), 1000L);
            chatAttachAlertPhotoLayout.x0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.N0 = 0.0f;
            chatAttachAlertPhotoLayout.e0.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.e0.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.F0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.K1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    hu6 hu6Var = (hu6) ChatAttachAlertPhotoLayout.K1.get(i);
                    new File(hu6Var.I).delete();
                    if (hu6Var.h != null) {
                        new File(hu6Var.h).delete();
                    }
                    if (hu6Var.c != null) {
                        new File(hu6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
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
        f32 f32Var = this.c.d;
        if (!f32Var.G0 && !f32Var.I0) {
            return true;
        }
        return false;
    }
}
