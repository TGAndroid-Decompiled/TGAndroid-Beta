package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ih8 implements TextWatcher {
    public final byte a;
    public final wh8 b;

    public ih8(wh8 wh8Var, byte b) {
        this.a = b;
        this.b = wh8Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        wh8 wh8Var = this.b;
        switch (b) {
            case 0:
                if (!wh8Var.d1 && wh8Var.X0 != 0 && wh8Var.c0[0].length() == wh8Var.X0) {
                    wh8Var.P.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = wh8Var.Y0;
                HashMap hashMap = wh8Var.a1;
                if (!wh8Var.d1) {
                    wh8Var.d1 = true;
                    String i = ao8.i(wh8Var.c0[1].getText().toString(), false);
                    wh8Var.c0[1].setText(i);
                    rs5 rs5Var = (rs5) wh8Var.c0[2];
                    if (i.length() == 0) {
                        rs5Var.setHintText((String) null);
                        rs5Var.setHint(xo6.M0(2131746934, null));
                        wh8Var.c0[0].setText(xo6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        wh8Var.c0[1].setText(substring);
                                        str = i.substring(i2) + wh8Var.c0[2].getText().toString();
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
                                str = i.substring(1) + wh8Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = wh8Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            wh8Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) wh8Var.b1.get(i);
                            if (str3 != null) {
                                rs5Var.setHintText(str3.replace('X', (char) 8211));
                                rs5Var.setHint((CharSequence) null);
                            }
                        } else {
                            rs5Var.setHintText((String) null);
                            rs5Var.setHint(xo6.M0(2131746934, null));
                            wh8Var.c0[0].setText(xo6.M0(2131742202, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = wh8Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            rs5Var.requestFocus();
                            rs5Var.setText(str);
                            rs5Var.setSelection(rs5Var.length());
                        }
                    }
                    wh8Var.d1 = false;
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
