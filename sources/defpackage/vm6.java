package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vm6 extends uya {
    public final cp6 E;
    public final EditTextBoldCursor a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final fd9 e;
    public Bundle f;
    public boolean h;
    public TL_account.Password n;
    public String r;
    public String s;
    public String w;
    public String x;
    public final n48 y;

    public vm6(defpackage.cp6 r21, android.content.Context r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm6.<init>(cp6, android.content.Context):void");
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        this.h = false;
        this.E.H1(true, true);
        this.f = null;
        return true;
    }

    @Override
    public final void e() {
        this.h = false;
    }

    @Override
    public String getHeaderName() {
        return wi6.M0(2131748395, "LoginPassword");
    }

    @Override
    public final void h(String str) {
        if (!this.h && this.n != null) {
            String obj = this.a.getText().toString();
            if (obj.length() == 0) {
                if (this.E.getParentActivity() == null) {
                    return;
                }
                cp6.N1(this.y, true);
                return;
            }
            this.h = true;
            this.E.K1(0, true);
            Utilities.e.b(new n86(this, obj, (byte) 20));
        }
    }

    @Override
    public final void j() {
        bm.h3(new v86(this, (byte) 11), cp6.D0);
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
            bm.x1(editTextBoldCursor);
            return;
        }
        editTextBoldCursor.setText("");
        this.f = bundle;
        String string = bundle.getString("password");
        this.r = string;
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            this.n = TL_account.Password.TLdeserialize(serializedData, serializedData.readInt32(false), false);
        }
        this.s = bundle.getString("phoneFormated");
        this.w = bundle.getString("phoneHash");
        this.x = bundle.getString("code");
        TL_account.Password password = this.n;
        if (password != null && !TextUtils.isEmpty(password.hint)) {
            editTextBoldCursor.setHint(this.n.hint);
        } else {
            editTextBoldCursor.setHint((CharSequence) null);
        }
    }

    @Override
    public final void updateColors() {
        int i = p0c.A6;
        this.d.setTextColor(p0c.v0(null, i, false));
        this.b.setTextColor(p0c.v0(null, p0c.x6, false));
        int v0 = p0c.v0(null, i, false);
        EditTextBoldCursor editTextBoldCursor = this.a;
        editTextBoldCursor.setTextColor(v0);
        editTextBoldCursor.setCursorColor(p0c.v0(null, i, false));
        editTextBoldCursor.setHintTextColor(p0c.v0(null, p0c.B6, false));
        this.c.setTextColor(p0c.v0(null, p0c.k6, false));
        this.y.f();
    }
}
