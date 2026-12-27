package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;
public final class hj8 implements TextWatcher {
    public final byte a;
    public final p b;

    public hj8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        String str2;
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                if (pVar.g0 != 0 && editable.length() == pVar.g0) {
                    pVar.O0(false);
                    return;
                }
                return;
            default:
                HashMap hashMap = pVar.c;
                if (!pVar.q0) {
                    pVar.q0 = true;
                    String i = wn8.i(pVar.f[8].getText().toString(), false);
                    pVar.f[8].setText(i);
                    is5 is5Var = (is5) pVar.f[9];
                    if (i.length() == 0) {
                        is5Var.setHintText((String) null);
                        is5Var.setHint(qo6.M0(2131746937, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        pVar.f[8].setText(substring);
                                        str = i.substring(i2) + pVar.f[9].getText().toString();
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
                                str = i.substring(1) + pVar.f[9].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = pVar.f[8];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str3 = (String) hashMap.get(i);
                        if (str3 != null && pVar.a.indexOf(str3) != -1 && (str2 = (String) pVar.d.get(i)) != null) {
                            is5Var.setHintText(str2.replace('X', (char) 8211));
                            is5Var.setHint((CharSequence) null);
                        } else {
                            is5Var.setHintText((String) null);
                            is5Var.setHint(qo6.M0(2131746937, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = pVar.f[8];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            is5Var.requestFocus();
                            is5Var.setText(str);
                            is5Var.setSelection(is5Var.length());
                        }
                    }
                    pVar.q0 = false;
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
