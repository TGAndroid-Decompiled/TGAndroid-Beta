package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class s38 implements TextWatcher {
    public final byte a;
    public final g48 b;

    public s38(g48 g48Var, byte b) {
        this.a = b;
        this.b = g48Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        g48 g48Var = this.b;
        switch (b) {
            case 0:
                if (!g48Var.a1 && g48Var.U0 != 0 && g48Var.Z[0].length() == g48Var.U0) {
                    g48Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = g48Var.V0;
                HashMap hashMap = g48Var.X0;
                if (!g48Var.a1) {
                    g48Var.a1 = true;
                    String h = ka8.h(g48Var.Z[1].getText().toString(), false);
                    g48Var.Z[1].setText(h);
                    ii5 ii5Var = (ii5) g48Var.Z[2];
                    if (h.length() == 0) {
                        ii5Var.setHintText((String) null);
                        ii5Var.setHint(xd6.M0(2131747091, null));
                        g48Var.Z[0].setText(xd6.M0(2131752091, null));
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring = h.substring(0, i);
                                    if (((String) hashMap.get(substring)) != null) {
                                        g48Var.Z[1].setText(substring);
                                        str = h.substring(i) + g48Var.Z[2].getText().toString();
                                        h = substring;
                                        z = true;
                                    } else {
                                        i--;
                                    }
                                } else {
                                    z = false;
                                    str = null;
                                }
                            }
                            if (!z) {
                                str = h.substring(1) + g48Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = g48Var.Z[1];
                                h = h.substring(0, 1);
                                editTextBoldCursor.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(h);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            g48Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) g48Var.Y0.get(h);
                            if (str3 != null) {
                                ii5Var.setHintText(str3.replace('X', (char) 8211));
                                ii5Var.setHint((CharSequence) null);
                            }
                        } else {
                            ii5Var.setHintText((String) null);
                            ii5Var.setHint(xd6.M0(2131747091, null));
                            g48Var.Z[0].setText(xd6.M0(2131742409, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = g48Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            ii5Var.requestFocus();
                            ii5Var.setText(str);
                            ii5Var.setSelection(ii5Var.length());
                        }
                    }
                    g48Var.a1 = false;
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
