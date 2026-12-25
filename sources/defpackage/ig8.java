package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ig8 implements TextWatcher {
    public final byte a;
    public final wg8 b;

    public ig8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                if (!wg8Var.d1 && wg8Var.X0 != 0 && wg8Var.c0[0].length() == wg8Var.X0) {
                    wg8Var.P.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = wg8Var.Y0;
                HashMap hashMap = wg8Var.a1;
                if (!wg8Var.d1) {
                    wg8Var.d1 = true;
                    String i = an8.i(wg8Var.c0[1].getText().toString(), false);
                    wg8Var.c0[1].setText(i);
                    ns5 ns5Var = (ns5) wg8Var.c0[2];
                    if (i.length() == 0) {
                        ns5Var.setHintText((String) null);
                        ns5Var.setHint(uo6.M0(2131746937, null));
                        wg8Var.c0[0].setText(uo6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        wg8Var.c0[1].setText(substring);
                                        str = i.substring(i2) + wg8Var.c0[2].getText().toString();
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
                                str = i.substring(1) + wg8Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = wg8Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            wg8Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) wg8Var.b1.get(i);
                            if (str3 != null) {
                                ns5Var.setHintText(str3.replace('X', (char) 8211));
                                ns5Var.setHint((CharSequence) null);
                            }
                        } else {
                            ns5Var.setHintText((String) null);
                            ns5Var.setHint(uo6.M0(2131746937, null));
                            wg8Var.c0[0].setText(uo6.M0(2131742205, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = wg8Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            ns5Var.requestFocus();
                            ns5Var.setText(str);
                            ns5Var.setSelection(ns5Var.length());
                        }
                    }
                    wg8Var.d1 = false;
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
