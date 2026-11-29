package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v28 implements TextWatcher {
    public final byte a;
    public final j38 b;

    public v28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        String str;
        int indexOf;
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                if (!j38Var.a1 && j38Var.U0 != 0 && j38Var.Z[0].length() == j38Var.U0) {
                    j38Var.M.callOnClick();
                    return;
                }
                return;
            default:
                ArrayList arrayList = j38Var.V0;
                HashMap hashMap = j38Var.X0;
                if (!j38Var.a1) {
                    j38Var.a1 = true;
                    String h = o98.h(j38Var.Z[1].getText().toString(), false);
                    j38Var.Z[1].setText(h);
                    zh5 zh5Var = (zh5) j38Var.Z[2];
                    if (h.length() == 0) {
                        zh5Var.setHintText((String) null);
                        zh5Var.setHint(nd6.M0(2131747067, null));
                        j38Var.Z[0].setText(nd6.M0(2131752067, null));
                    } else {
                        int i = 4;
                        if (h.length() > 4) {
                            while (true) {
                                if (i >= 1) {
                                    String substring = h.substring(0, i);
                                    if (((String) hashMap.get(substring)) != null) {
                                        j38Var.Z[1].setText(substring);
                                        str = h.substring(i) + j38Var.Z[2].getText().toString();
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
                                str = h.substring(1) + j38Var.Z[2].getText().toString();
                                EditTextBoldCursor editTextBoldCursor = j38Var.Z[1];
                                h = h.substring(0, 1);
                                editTextBoldCursor.setText(h);
                            }
                        } else {
                            z = false;
                            str = null;
                        }
                        String str2 = (String) hashMap.get(h);
                        if (str2 != null && (indexOf = arrayList.indexOf(str2)) != -1) {
                            j38Var.Z[0].setText((CharSequence) arrayList.get(indexOf));
                            String str3 = (String) j38Var.Y0.get(h);
                            if (str3 != null) {
                                zh5Var.setHintText(str3.replace('X', (char) 8211));
                                zh5Var.setHint((CharSequence) null);
                            }
                        } else {
                            zh5Var.setHintText((String) null);
                            zh5Var.setHint(nd6.M0(2131747067, null));
                            j38Var.Z[0].setText(nd6.M0(2131742458, null));
                        }
                        if (!z) {
                            EditTextBoldCursor editTextBoldCursor2 = j38Var.Z[1];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.getText().length());
                        }
                        if (str != null) {
                            zh5Var.requestFocus();
                            zh5Var.setText(str);
                            zh5Var.setSelection(zh5Var.length());
                        }
                    }
                    j38Var.a1 = false;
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
