package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class k82 implements z22 {
    public final e a;
    public final glc b;
    public final o51 c;

    public k82(o51 o51Var, glc glcVar, e eVar) {
        this.a = eVar;
        this.b = glcVar;
        this.c = o51Var;
    }

    @Override
    public final void l(p1 p1Var) {
        dv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        glc glcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new j82(glcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ?? obj2 = new Object();
                String str = null;
                if (obj instanceof hu6) {
                    hu6 hu6Var = (hu6) obj;
                    String str2 = hu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.c = hu6Var.I;
                    }
                    obj2.e = hu6Var.c;
                    obj2.f = hu6Var.g;
                    obj2.k = hu6Var.s;
                    obj2.p = hu6Var.d();
                    obj2.z = hu6Var.m;
                    obj2.q = true;
                    obj2.o = hu6Var.b;
                    CharSequence charSequence = hu6Var.a;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    }
                    obj2.d = str;
                    obj2.i = hu6Var.n;
                    obj2.j = hu6Var.r;
                    obj2.h = hu6Var.x;
                    obj2.v = hu6Var.S;
                    obj2.y = hu6Var;
                } else if (obj instanceof lu6) {
                    lu6 lu6Var = (lu6) obj;
                    String str3 = lu6Var.h;
                    if (str3 != null) {
                        obj2.c = str3;
                    } else {
                        obj2.l = lu6Var;
                    }
                    obj2.e = lu6Var.c;
                    obj2.f = lu6Var.g;
                    obj2.k = lu6Var.s;
                    CharSequence charSequence2 = lu6Var.I;
                    if (charSequence2 != null) {
                        str = charSequence2.toString();
                    }
                    obj2.d = str;
                    obj2.i = lu6Var.n;
                    obj2.j = lu6Var.r;
                    obj2.h = lu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = lu6Var.N;
                    if (botInlineResult != null && lu6Var.H) {
                        obj2.m = botInlineResult;
                        obj2.n = lu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                glcVar.a(new ep8(obj2));
            }
        }
        o51Var.W(true);
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
