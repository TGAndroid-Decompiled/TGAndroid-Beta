package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d78 implements TextWatcher {
    public final byte a;
    public final r78 b;

    public d78(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                if (!r78Var.a1 && r78Var.U0 != 0 && r78Var.Z[0].length() == r78Var.U0) {
                    r78Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = r78Var.V0;
                HashMap hashMap = r78Var.X0;
                if (!r78Var.a1) {
                    r78Var.a1 = true;
                    String i = ud8.i(r78Var.Z[1].getText().toString(), false);
                    r78Var.Z[1].setText(i);
                    pk5 pk5Var = (pk5) r78Var.Z[2];
                    if (i.length() == 0) {
                        pk5Var.setHintText((String) null);
                        pk5Var.setHint(fg6.M0(2131747047, null));
                        r78Var.Z[0].setText(fg6.M0(2131752092, null));
                    } else {
                        int i2 = 4;
                        if (i.length() > 4) {
                            while (true) {
                                if (i2 >= 1) {
                                    String substring = i.substring(0, i2);
                                    if (((String) hashMap.get(substring)) != null) {
                                        r78Var.Z[1].setText(substring);
                                        str = i.substring(i2) + r78Var.Z[2].getText().toString();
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
                                str = i.substring(1) + r78Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = r78Var.Z[1];
                                i = i.substring(0, 1);
                                editTextBoldCursor.setText(i);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(i);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            r78Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) r78Var.Y0.get(i);
                            if (str3 != null) {
                                pk5Var.setHintText(str3.replace('X', (char) 8211));
                                pk5Var.setHint((CharSequence) null);
                            }
                        } else {
                            pk5Var.setHintText((String) null);
                            pk5Var.setHint(fg6.M0(2131747047, null));
                            r78Var.Z[0].setText(fg6.M0(2131742359, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = r78Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            pk5Var.requestFocus();
                            pk5Var.setText(str);
                            pk5Var.setSelection(pk5Var.length());
                        }
                    }
                    r78Var.a1 = false;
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
