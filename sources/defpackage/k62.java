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
public final class k62 extends s62 {
    public final boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public k62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.q0();
        chatAttachAlertPhotoLayout.E(ChatAttachAlertPhotoLayout.z1.size());
    }

    @Override
    public final void F() {
        j62 j62Var = this.c.F;
        int childCount = j62Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = j62Var.getChildAt(i);
            if (childAt instanceof ma8) {
                ma8 ma8Var = (ma8) childAt;
                ma8Var.a.getImageReceiver().v0(true, true);
                ma8Var.g(true);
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
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        o22 o22Var = this.c.b;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.y1;
        if (!arrayList.isEmpty() && !o22Var.P1) {
            if (qhcVar != null && i >= 0 && i < arrayList.size()) {
                ((lq6) arrayList.get(i)).s = qhcVar;
            }
            e eVar = o22Var.Z1;
            if (!(eVar instanceof zv1) || !((zv1) eVar).x()) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    lq6 lq6Var = (lq6) ChatAttachAlertPhotoLayout.y1.get(i4);
                    if (lq6Var.x <= 0) {
                        hm.e(lq6Var.I);
                    }
                }
            }
            o22Var.F0();
            PhotoViewer.r0();
            PhotoViewer.r0().P = false;
            PhotoViewer.r0().v2 = false;
            jk.X(o22Var.G3, o22Var.W0(), o22Var.S0() + ChatAttachAlertPhotoLayout.z1.size(), new e62(this, z2, z, i2));
        }
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.x1;
        this.c.o0();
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
        boolean z = ChatAttachAlertPhotoLayout.x1;
    }

    @Override
    public final hp5 k(int i) {
        return null;
    }

    @Override
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.q0;
        chatAttachAlertPhotoLayout.u0 = false;
        if (ChatAttachAlertPhotoLayout.x1) {
            o22 o22Var = chatAttachAlertPhotoLayout.b;
            o22Var.W3.H0(0, true, true, 0, 0, 0L, o22Var.b1(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.c0) {
            chatAttachAlertPhotoLayout.l0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.r.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.C0(false);
    }

    @Override
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.c0 && chatAttachAlertPhotoLayout.Q != null) {
            hm.d3(new zo1(this, (byte) 25), 1000L);
            chatAttachAlertPhotoLayout.m0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.C0 = 0.0f;
            chatAttachAlertPhotoLayout.Q.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.Q.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.u0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.y1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    lq6 lq6Var = (lq6) ChatAttachAlertPhotoLayout.y1.get(i);
                    new File(lq6Var.I).delete();
                    if (lq6Var.h != null) {
                        new File(lq6Var.h).delete();
                    }
                    if (lq6Var.c != null) {
                        new File(lq6Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.y1.clear();
                ChatAttachAlertPhotoLayout.A1.clear();
                ChatAttachAlertPhotoLayout.z1.clear();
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
        o22 o22Var = this.c.b;
        if (!o22Var.z1 && !o22Var.B1) {
            return true;
        }
        return false;
    }
}
