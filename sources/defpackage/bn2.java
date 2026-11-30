package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bn2 extends LinearLayout {
    public final an2 a;
    public final an2 b;
    public final an2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final cn2 f;

    public bn2(cn2 cn2Var, Context context) {
        super(context);
        this.f = cn2Var;
        setOrientation(1);
        setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        an2 an2Var = new an2(cn2Var, context);
        this.a = an2Var;
        an2Var.a(0);
        addView(an2Var, rwe.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        an2 an2Var2 = new an2(cn2Var, context);
        this.b = an2Var2;
        an2Var2.a(1);
        addView(an2Var2, rwe.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        an2 an2Var3 = new an2(cn2Var, context);
        this.c = an2Var3;
        an2Var3.a(2);
        addView(an2Var3, rwe.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, rwe.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(xd6.M0(2131747384, null).toUpperCase());
        textView.setTypeface(hl.o());
        linearLayout.addView(textView, rwe.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(xrb.b0(hl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(xd6.M0(2131751311, null), 6);
        editTextBoldCursor.setTypeface(hl.o());
        editTextBoldCursor.addTextChangedListener(new i38(this));
        editTextBoldCursor.setOnFocusChangeListener(new ts0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new mh((byte) 3));
        linearLayout.addView(editTextBoldCursor, rwe.o(72, 36));
    }
}
