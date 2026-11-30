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
public final class p52 extends w52 {
    public final boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public p52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.o0();
        chatAttachAlertPhotoLayout.E(ChatAttachAlertPhotoLayout.v1.size());
    }

    @Override
    public final void F() {
        o52 o52Var = this.c.F;
        int childCount = o52Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = o52Var.getChildAt(i);
            if (childAt instanceof ba8) {
                ba8 ba8Var = (ba8) childAt;
                ba8Var.a.getImageReceiver().v0(true, true);
                ba8Var.g(true);
            }
        }
    }

    @Override
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.b.P1) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        s12 s12Var = this.c.b;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.u1;
        if (!arrayList.isEmpty() && !s12Var.P1) {
            if (fhcVar != null && i >= 0 && i < arrayList.size()) {
                ((rp6) arrayList.get(i)).s = fhcVar;
            }
            e eVar = s12Var.Z1;
            if (!(eVar instanceof cv1) || !((cv1) eVar).y()) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    rp6 rp6Var = (rp6) ChatAttachAlertPhotoLayout.u1.get(i4);
                    if (rp6Var.x <= 0) {
                        gl.e(rp6Var.I);
                    }
                }
            }
            s12Var.F0();
            PhotoViewer.q0();
            PhotoViewer.q0().P = false;
            PhotoViewer.q0().v2 = false;
            ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + ChatAttachAlertPhotoLayout.v1.size(), new j52(this, z2, z, i2));
        }
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
        this.c.m0();
    }

    @Override
    public final boolean h() {
        if (this.c.b.P3 != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.t1;
    }

    @Override
    public final lo5 k(int i) {
        return null;
    }

    @Override
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.q0;
        chatAttachAlertPhotoLayout.u0 = false;
        if (ChatAttachAlertPhotoLayout.t1) {
            s12 s12Var = chatAttachAlertPhotoLayout.b;
            s12Var.W3.z0(0, true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.c0) {
            chatAttachAlertPhotoLayout.j0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.r.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.B0(false);
    }

    @Override
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.c0 && chatAttachAlertPhotoLayout.Q != null) {
            gl.e3(new io1(this, (byte) 23), 1000L);
            chatAttachAlertPhotoLayout.m0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.C0 = 0.0f;
            chatAttachAlertPhotoLayout.Q.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.Q.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.u0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.u1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    rp6 rp6Var = (rp6) ChatAttachAlertPhotoLayout.u1.get(i);
                    new File(rp6Var.I).delete();
                    if (rp6Var.h != null) {
                        new File(rp6Var.h).delete();
                    }
                    if (rp6Var.c != null) {
                        new File(rp6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.u1.clear();
                ChatAttachAlertPhotoLayout.w1.clear();
                ChatAttachAlertPhotoLayout.v1.clear();
                chatAttachAlertPhotoLayout.q0.setVisibility(4);
                chatAttachAlertPhotoLayout.r.setVisibility(8);
                chatAttachAlertPhotoLayout.H.f();
                chatAttachAlertPhotoLayout.w.f();
                chatAttachAlertPhotoLayout.b.G1(0);
            }
        }
        return true;
    }

    @Override
    public final boolean y() {
        s12 s12Var = this.c.b;
        if (!s12Var.z1 && !s12Var.B1) {
            return true;
        }
        return false;
    }
}
