package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class iq2 extends LinearLayout {
    public final gq2 a;
    public final gq2 b;
    public final gq2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final jq2 f;

    public iq2(jq2 jq2Var, Context context) {
        super(context);
        this.f = jq2Var;
        setOrientation(1);
        setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        gq2 gq2Var = new gq2(jq2Var, context);
        this.a = gq2Var;
        gq2Var.a(0);
        addView(gq2Var, zdf.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        gq2 gq2Var2 = new gq2(jq2Var, context);
        this.b = gq2Var2;
        gq2Var2.a(1);
        addView(gq2Var2, zdf.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        gq2 gq2Var3 = new gq2(jq2Var, context);
        this.c = gq2Var3;
        gq2Var3.a(2);
        addView(gq2Var3, zdf.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, zdf.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(on6.M0(2131747271, null).toUpperCase());
        textView.setTypeface(cm.o());
        linearLayout.addView(textView, zdf.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(j6c.Y(cm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(on6.M0(2131751313, null), 6);
        editTextBoldCursor.setTypeface(cm.o());
        editTextBoldCursor.addTextChangedListener(new hq2(this));
        editTextBoldCursor.setOnFocusChangeListener(new qu0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new hi((byte) 3));
        linearLayout.addView(editTextBoldCursor, zdf.o(72, 36));
    }
}
