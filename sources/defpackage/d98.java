package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d98 implements TextWatcher {
    public final byte a;
    public final r98 b;

    public d98(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                if (!r98Var.a1 && r98Var.U0 != 0 && r98Var.Z[0].length() == r98Var.U0) {
                    r98Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = r98Var.V0;
                HashMap hashMap = r98Var.X0;
                if (!r98Var.a1) {
                    r98Var.a1 = true;
                    String i = vf8.i(r98Var.Z[1].getText().toString(), false);
                    r98Var.Z[1].setText(i);
                    pm5 pm5Var = (pm5) r98Var.Z[2];
                    if (i.length() == 0) {
                        pm5Var.setHintText((String) null);
                        pm5Var.setHint(hi6.M0(2131747014, null));
                        r98Var.Z[0].setText(hi6.M0(2131752093, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        r98Var.Z[1].setText(substring);
                                        str = i.substring(i2) + r98Var.Z[2].getText().toString();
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
                                str = i.substring(1) + r98Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = r98Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            r98Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) r98Var.Y0.get(i);
                            if (str3 != null) {
                                pm5Var.setHintText(str3.replace('X', (char) 8211));
                                pm5Var.setHint((CharSequence) null);
                            }
                        } else {
                            pm5Var.setHintText((String) null);
                            pm5Var.setHint(hi6.M0(2131747014, null));
                            r98Var.Z[0].setText(hi6.M0(2131742316, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = r98Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            pm5Var.requestFocus();
                            pm5Var.setText(str);
                            pm5Var.setSelection(pm5Var.length());
                        }
                    }
                    r98Var.a1 = false;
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
