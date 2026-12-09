package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class i88 implements TextWatcher {
    public final byte a;
    public final w88 b;

    public i88(w88 w88Var, byte b) {
        this.a = b;
        this.b = w88Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        w88 w88Var = this.b;
        switch (b) {
            case 0:
                if (!w88Var.a1 && w88Var.U0 != 0 && w88Var.Z[0].length() == w88Var.U0) {
                    w88Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = w88Var.V0;
                HashMap hashMap = w88Var.X0;
                if (!w88Var.a1) {
                    w88Var.a1 = true;
                    String i = ze8.i(w88Var.Z[1].getText().toString(), false);
                    w88Var.Z[1].setText(i);
                    tl5 tl5Var = (tl5) w88Var.Z[2];
                    if (i.length() == 0) {
                        tl5Var.setHintText((String) null);
                        tl5Var.setHint(kh6.M0(2131747038, null));
                        w88Var.Z[0].setText(kh6.M0(2131752092, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        w88Var.Z[1].setText(substring);
                                        str = i.substring(i2) + w88Var.Z[2].getText().toString();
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
                                str = i.substring(1) + w88Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = w88Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            w88Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) w88Var.Y0.get(i);
                            if (str3 != null) {
                                tl5Var.setHintText(str3.replace('X', (char) 8211));
                                tl5Var.setHint((CharSequence) null);
                            }
                        } else {
                            tl5Var.setHintText((String) null);
                            tl5Var.setHint(kh6.M0(2131747038, null));
                            w88Var.Z[0].setText(kh6.M0(2131742350, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = w88Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            tl5Var.requestFocus();
                            tl5Var.setText(str);
                            tl5Var.setSelection(tl5Var.length());
                        }
                    }
                    w88Var.a1 = false;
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
