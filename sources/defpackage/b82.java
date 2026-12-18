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
public final class b82 extends k82 {
    public final boolean b;
    public final ChatAttachAlertPhotoLayout c;

    public b82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, boolean z) {
        super(chatAttachAlertPhotoLayout);
        this.c = chatAttachAlertPhotoLayout;
        this.b = z;
    }

    @Override
    public final void C() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        chatAttachAlertPhotoLayout.L0();
        chatAttachAlertPhotoLayout.O(ChatAttachAlertPhotoLayout.V1.size());
    }

    @Override
    public final void F() {
        a82 a82Var = this.c.T;
        int childCount = a82Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = a82Var.getChildAt(i);
            if (childAt instanceof mn8) {
                mn8 mn8Var = (mn8) childAt;
                mn8Var.a.getImageReceiver().u0(true, true);
                mn8Var.k(true);
            }
        }
    }

    @Override
    public final boolean J() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (!chatAttachAlertPhotoLayout.d.Z0) {
            int i = Settings.System.getInt(chatAttachAlertPhotoLayout.getContext().getContentResolver(), "accelerometer_rotation", 0);
            if (this.b || i == 1) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        d42 d42Var = this.c.d;
        ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
        if (!arrayList.isEmpty() && !d42Var.Z0) {
            if (bycVar != null && i >= 0 && i < arrayList.size()) {
                ((p07) arrayList.get(i)).s = bycVar;
            }
            e eVar = d42Var.n1;
            if (!(eVar instanceof zw1) || !((zw1) eVar).B()) {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    p07 p07Var = (p07) ChatAttachAlertPhotoLayout.U1.get(i4);
                    if (p07Var.x <= 0) {
                        cm.e(p07Var.I);
                    }
                }
            }
            d42Var.B();
            PhotoViewer.q0();
            PhotoViewer.q0().S = false;
            PhotoViewer.q0().y2 = false;
            ek.X(d42Var.Q2, d42Var.j0(), d42Var.e0() + ChatAttachAlertPhotoLayout.V1.size(), new v72(this, z2, z, i2));
        }
    }

    @Override
    public final boolean T() {
        return false;
    }

    @Override
    public final void e() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        this.c.J0();
    }

    @Override
    public final boolean h() {
        if (this.c.d.Z2 != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        boolean z = ChatAttachAlertPhotoLayout.T1;
    }

    @Override
    public final sy5 k(int i) {
        return null;
    }

    @Override
    public final void n() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        TextView textView = chatAttachAlertPhotoLayout.E0;
        chatAttachAlertPhotoLayout.I0 = false;
        if (ChatAttachAlertPhotoLayout.T1) {
            d42 d42Var = chatAttachAlertPhotoLayout.d;
            d42Var.g3.G0(0, true, true, 0, 0, 0L, d42Var.v0(), false, 0L);
            return;
        }
        if (!chatAttachAlertPhotoLayout.q0) {
            chatAttachAlertPhotoLayout.G0(false);
        }
        textView.setVisibility(0);
        chatAttachAlertPhotoLayout.N.setVisibility(0);
        textView.setAlpha(1.0f);
        chatAttachAlertPhotoLayout.a1(false);
    }

    @Override
    public final boolean t() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.c;
        if (chatAttachAlertPhotoLayout.q0 && chatAttachAlertPhotoLayout.h0 != null) {
            cm.g3(new fq1(this, (byte) 24), 1000L);
            chatAttachAlertPhotoLayout.A0.b(false, 0.0f);
            chatAttachAlertPhotoLayout.Q0 = 0.0f;
            chatAttachAlertPhotoLayout.h0.setZoom(0.0f);
            CameraController.getInstance().startPreview(chatAttachAlertPhotoLayout.h0.getCameraSession());
        }
        if (chatAttachAlertPhotoLayout.I0) {
            ArrayList arrayList = ChatAttachAlertPhotoLayout.U1;
            if (arrayList.size() == 1) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    p07 p07Var = (p07) ChatAttachAlertPhotoLayout.U1.get(i);
                    new File(p07Var.I).delete();
                    if (p07Var.h != null) {
                        new File(p07Var.h).delete();
                    }
                    if (p07Var.c != null) {
                        new File(p07Var.c).delete();
                    }
                }
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.E0.setVisibility(4);
                chatAttachAlertPhotoLayout.N.setVisibility(8);
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                chatAttachAlertPhotoLayout.d.m1(0);
            }
        }
        return true;
    }

    @Override
    public final boolean y() {
        d42 d42Var = this.c.d;
        if (!d42Var.J0 && !d42Var.L0) {
            return true;
        }
        return false;
    }
}
