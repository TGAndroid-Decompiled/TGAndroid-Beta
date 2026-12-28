package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class oo2 extends LinearLayout {
    public final mo2 a;
    public final mo2 b;
    public final mo2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final po2 f;

    public oo2(po2 po2Var, Context context) {
        super(context);
        this.f = po2Var;
        setOrientation(1);
        setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        mo2 mo2Var = new mo2(po2Var, context);
        this.a = mo2Var;
        mo2Var.a(0);
        addView(mo2Var, nqh.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        mo2 mo2Var2 = new mo2(po2Var, context);
        this.b = mo2Var2;
        mo2Var2.a(1);
        addView(mo2Var2, nqh.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        mo2 mo2Var3 = new mo2(po2Var, context);
        this.c = mo2Var3;
        mo2Var3.a(2);
        addView(mo2Var3, nqh.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, nqh.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(ki6.M0(2131747230, null).toUpperCase());
        textView.setTypeface(nm.o());
        linearLayout.addView(textView, nqh.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(aje.Z(nm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(ki6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(nm.o());
        editTextBoldCursor.addTextChangedListener(new no2(this));
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new xi((byte) 3));
        linearLayout.addView(editTextBoldCursor, nqh.o(72, 36));
    }
}
