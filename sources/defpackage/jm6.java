package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jm6 extends fva {
    public final po6 H;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final sa9 e;
    public Bundle f;
    public boolean h;
    public p3d n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final f38 y;

    public jm6(defpackage.po6 r21, android.content.Context r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm6.<init>(po6, android.content.Context):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.h = false;
        this.H.O1(true, true);
        this.f = null;
        return true;
    }

    @Override
    public final void e() {
        this.h = false;
    }

    @Override
    public String getHeaderName() {
        return ki6.M0(2131748365, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        if (!this.h && this.n != null) {
            String obj = this.a.getText().toString();
            if (obj.length() == 0) {
                if (this.H.getParentActivity() == null) {
                    return;
                }
                po6.U1(this.y, true);
                return;
            }
            this.h = true;
            this.H.R1(0, true);
            Utilities.e.b(new j66(this, obj, (byte) 28));
        }
    }

    @Override
    public final void j() {
        nm.i3(new xy5(this, (byte) 19), po6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("passview_params");
        this.f = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("passview_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("passview_code", obj);
        }
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundle.putBundle("passview_params", bundle2);
        }
    }

    @Override
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        boolean isEmpty = bundle.isEmpty();
        EditTextBoldCursor editTextBoldCursor = this.a;
        if (isEmpty) {
            nm.x1(editTextBoldCursor);
            return;
        }
        editTextBoldCursor.setText("");
        this.f = bundle;
        String string = bundle.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.w(string));
            this.n = p3d.a(serializedData, serializedData.readInt32(false), false);
        }
        this.s = bundle.getString("phoneFormated");
        this.w = bundle.getString("phoneHash");
        this.x = bundle.getString("code");
        p3d p3dVar = this.n;
        if (p3dVar != null && !TextUtils.isEmpty(p3dVar.hint)) {
            editTextBoldCursor.setHint(this.n.hint);
        } else {
            editTextBoldCursor.setHint((CharSequence) null);
        }
    }

    @Override
    public final void updateColors() {
        int i = aje.A6;
        this.d.setTextColor(aje.v0(null, i, false));
        this.b.setTextColor(aje.v0(null, aje.x6, false));
        int v0 = aje.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(aje.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(aje.v0(null, aje.B6, false));
        this.c.setTextColor(aje.v0(null, aje.k6, false));
        this.y.f();
    }
}
