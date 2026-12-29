package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class po2 extends LinearLayout {
    public final no2 a;
    public final no2 b;
    public final no2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final qo2 f;

    public po2(qo2 qo2Var, Context context) {
        super(context);
        this.f = qo2Var;
        setOrientation(1);
        setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        no2 no2Var = new no2(qo2Var, context);
        this.a = no2Var;
        no2Var.a(0);
        addView(no2Var, euh.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        no2 no2Var2 = new no2(qo2Var, context);
        this.b = no2Var2;
        no2Var2.a(1);
        addView(no2Var2, euh.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        no2 no2Var3 = new no2(qo2Var, context);
        this.c = no2Var3;
        no2Var3.a(2);
        addView(no2Var3, euh.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, euh.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(fj6.M0(2131747197, null).toUpperCase());
        textView.setTypeface(nm.o());
        linearLayout.addView(textView, euh.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(yle.Z(nm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(fj6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(nm.o());
        editTextBoldCursor.addTextChangedListener(new oo2(this));
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new xi((byte) 3));
        linearLayout.addView(editTextBoldCursor, euh.o(72, 36));
    }
}
