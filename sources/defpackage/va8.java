package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class va8 implements TextWatcher {
    public final byte a;
    public final jb8 b;

    public va8(jb8 jb8Var, byte b) {
        this.a = b;
        this.b = jb8Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        jb8 jb8Var = this.b;
        switch (b) {
            case 0:
                if (!jb8Var.a1 && jb8Var.U0 != 0 && jb8Var.Z[0].length() == jb8Var.U0) {
                    jb8Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = jb8Var.V0;
                HashMap hashMap = jb8Var.X0;
                if (!jb8Var.a1) {
                    jb8Var.a1 = true;
                    String i = mh8.i(jb8Var.Z[1].getText().toString(), false);
                    jb8Var.Z[1].setText(i);
                    dn5 dn5Var = (dn5) jb8Var.Z[2];
                    if (i.length() == 0) {
                        dn5Var.setHintText((String) null);
                        dn5Var.setHint(wi6.M0(2131746965, null));
                        jb8Var.Z[0].setText(wi6.M0(2131752090, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        jb8Var.Z[1].setText(substring);
                                        str = i.substring(i2) + jb8Var.Z[2].getText().toString();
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
                                str = i.substring(1) + jb8Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = jb8Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            jb8Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) jb8Var.Y0.get(i);
                            if (str3 != null) {
                                dn5Var.setHintText(str3.replace('X', (char) 8211));
                                dn5Var.setHint((CharSequence) null);
                            }
                        } else {
                            dn5Var.setHintText((String) null);
                            dn5Var.setHint(wi6.M0(2131746965, null));
                            jb8Var.Z[0].setText(wi6.M0(2131742233, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = jb8Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            dn5Var.requestFocus();
                            dn5Var.setText(str);
                            dn5Var.setSelection(dn5Var.length());
                        }
                    }
                    jb8Var.a1 = false;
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
