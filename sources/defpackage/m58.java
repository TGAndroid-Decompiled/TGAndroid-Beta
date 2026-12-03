package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m58 implements TextWatcher {
    public final byte a;
    public final b68 b;

    public m58(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                if (!b68Var.a1 && b68Var.U0 != 0 && b68Var.Z[0].length() == b68Var.U0) {
                    b68Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = b68Var.V0;
                HashMap hashMap = b68Var.X0;
                if (!b68Var.a1) {
                    b68Var.a1 = true;
                    String i = fc8.i(b68Var.Z[1].getText().toString(), false);
                    b68Var.Z[1].setText(i);
                    ak5 ak5Var = (ak5) b68Var.Z[2];
                    if (i.length() == 0) {
                        ak5Var.setHintText((String) null);
                        ak5Var.setHint(pf6.M0(2131747086, null));
                        b68Var.Z[0].setText(pf6.M0(2131752091, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        b68Var.Z[1].setText(substring);
                                        str = i.substring(i2) + b68Var.Z[2].getText().toString();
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
                                str = i.substring(1) + b68Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = b68Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            b68Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) b68Var.Y0.get(i);
                            if (str3 != null) {
                                ak5Var.setHintText(str3.replace('X', (char) 8211));
                                ak5Var.setHint((CharSequence) null);
                            }
                        } else {
                            ak5Var.setHintText((String) null);
                            ak5Var.setHint(pf6.M0(2131747086, null));
                            b68Var.Z[0].setText(pf6.M0(2131742403, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = b68Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            ak5Var.requestFocus();
                            ak5Var.setText(str);
                            ak5Var.setSelection(ak5Var.length());
                        }
                    }
                    b68Var.a1 = false;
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
