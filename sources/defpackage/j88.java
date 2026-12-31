package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.m;
public final class j88 implements TextWatcher {
    public final byte a;
    public final m b;

    public j88(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        String str2;
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 0:
                if (mVar.g0 != 0 && editable.length() == mVar.g0) {
                    mVar.O0(false);
                    return;
                }
                return;
            default:
                HashMap hashMap = mVar.c;
                if (!mVar.q0) {
                    mVar.q0 = true;
                    String i = oc8.i(mVar.f[8].getText().toString(), false);
                    mVar.f[8].setText(i);
                    rj5 rj5Var = (rj5) mVar.f[9];
                    if (i.length() == 0) {
                        rj5Var.setHintText((String) null);
                        rj5Var.setHint(rf6.M0(2131746904, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        mVar.f[8].setText(substring);
                                        str = i.substring(i2) + mVar.f[9].getText().toString();
                                        i = substring;
                                        z = true;
                                    } else {
                                        i2--;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = i.substring(1) + mVar.f[9].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = mVar.f[8];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 != null && mVar.a.indexOf(str3) != -1 && (str2 = (String) mVar.d.get(i)) != null) {
                            rj5Var.setHintText(str2.replace('X', (char) 8211));
                            rj5Var.setHint((CharSequence) null);
                        } else {
                            rj5Var.setHintText((String) null);
                            rj5Var.setHint(rf6.M0(2131746904, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = mVar.f[8];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            rj5Var.requestFocus();
                            rj5Var.setText(str);
                            rj5Var.setSelection(rj5Var.length());
                        }
                    }
                    mVar.q0 = false;
                    return;
                }
                return;
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
