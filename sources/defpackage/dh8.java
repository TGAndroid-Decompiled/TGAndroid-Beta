package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class dh8 implements TextWatcher {
    public final byte a;
    public final rh8 b;

    public dh8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                if (!rh8Var.d1 && rh8Var.X0 != 0 && rh8Var.c0[0].length() == rh8Var.X0) {
                    rh8Var.P.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = rh8Var.Y0;
                HashMap hashMap = rh8Var.a1;
                if (!rh8Var.d1) {
                    rh8Var.d1 = true;
                    String i = wn8.i(rh8Var.c0[1].getText().toString(), false);
                    rh8Var.c0[1].setText(i);
                    is5 is5Var = (is5) rh8Var.c0[2];
                    if (i.length() == 0) {
                        is5Var.setHintText((String) null);
                        is5Var.setHint(qo6.M0(2131746937, null));
                        rh8Var.c0[0].setText(qo6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        rh8Var.c0[1].setText(substring);
                                        str = i.substring(i2) + rh8Var.c0[2].getText().toString();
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
                                str = i.substring(1) + rh8Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = rh8Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            rh8Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) rh8Var.b1.get(i);
                            if (str3 != null) {
                                is5Var.setHintText(str3.replace('X', (char) 8211));
                                is5Var.setHint((CharSequence) null);
                            }
                        } else {
                            is5Var.setHintText((String) null);
                            is5Var.setHint(qo6.M0(2131746937, null));
                            rh8Var.c0[0].setText(qo6.M0(2131742205, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = rh8Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            is5Var.requestFocus();
                            is5Var.setText(str);
                            is5Var.setSelection(is5Var.length());
                        }
                    }
                    rh8Var.d1 = false;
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
