package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h98 implements TextWatcher {
    public final byte a;
    public final u98 b;

    public h98(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                if (!u98Var.d1 && u98Var.X0 != 0 && u98Var.c0[0].length() == u98Var.X0) {
                    u98Var.P.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = u98Var.Y0;
                HashMap hashMap = u98Var.a1;
                if (!u98Var.d1) {
                    u98Var.d1 = true;
                    String i = sf8.i(u98Var.c0[1].getText().toString(), false);
                    u98Var.c0[1].setText(i);
                    tm5 tm5Var = (tm5) u98Var.c0[2];
                    if (i.length() == 0) {
                        tm5Var.setHintText((String) null);
                        tm5Var.setHint(ki6.M0(2131746937, null));
                        u98Var.c0[0].setText(ki6.M0(2131752057, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        u98Var.c0[1].setText(substring);
                                        str = i.substring(i2) + u98Var.c0[2].getText().toString();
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
                                str = i.substring(1) + u98Var.c0[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = u98Var.c0[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            u98Var.c0[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) u98Var.b1.get(i);
                            if (str3 != null) {
                                tm5Var.setHintText(str3.replace('X', (char) 8211));
                                tm5Var.setHint((CharSequence) null);
                            }
                        } else {
                            tm5Var.setHintText((String) null);
                            tm5Var.setHint(ki6.M0(2131746937, null));
                            u98Var.c0[0].setText(ki6.M0(2131742205, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = u98Var.c0[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            tm5Var.requestFocus();
                            tm5Var.setText(str);
                            tm5Var.setSelection(tm5Var.length());
                        }
                    }
                    u98Var.d1 = false;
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
