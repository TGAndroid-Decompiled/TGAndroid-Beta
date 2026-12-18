package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class lka extends i9 {
    public final mka c;

    public lka(mka mkaVar, Context context, y93 y93Var) {
        super(context, y93Var, false);
        this.c = mkaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(lq2.f(0.18f, -16777216, -1));
        mka mkaVar = this.c;
        uka ukaVar = mkaVar.y;
        tka tkaVar = ukaVar.I;
        if (tkaVar != null && tkaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231934;
        } else if (ukaVar.S.a) {
            i = 2131231929;
        } else {
            i = 2131231928;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744887;
        } else {
            i2 = 2131744888;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, on6.M0(i2, null), false, ukaVar.s);
        if (!ukaVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final lka b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lka lkaVar = this.b;
                switch (b) {
                    case 0:
                        uka ukaVar2 = lkaVar.c.y;
                        ika ikaVar = ukaVar2.S;
                        if (!ikaVar.a) {
                            ika ikaVar2 = ukaVar2.Q;
                            if (ikaVar2 != null) {
                                ikaVar.a = true;
                                ikaVar2.a = true;
                            } else {
                                ikaVar.a = true;
                            }
                            ukaVar2.g(true);
                            ukaVar2.e();
                            ukaVar2.R.a(ukaVar2);
                        }
                        lka lkaVar2 = ukaVar2.f;
                        if (lkaVar2 != null) {
                            lkaVar2.a();
                            return;
                        }
                        return;
                    default:
                        uka ukaVar3 = lkaVar.c.y;
                        ika ikaVar3 = ukaVar3.S;
                        if (ikaVar3.a) {
                            ika ikaVar4 = ukaVar3.Q;
                            if (ikaVar4 != null) {
                                ikaVar3.a = false;
                                ikaVar4.a = false;
                            } else {
                                ikaVar3.a = false;
                            }
                            ukaVar3.g(true);
                            ukaVar3.e();
                            ukaVar3.R.a(ukaVar3);
                        }
                        lka lkaVar3 = ukaVar3.f;
                        if (lkaVar3 != null) {
                            lkaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!ukaVar.S.a) {
            i3 = 2131231932;
        } else {
            i3 = 2131231931;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, on6.M0(2131744886, null), false, ukaVar.s);
        if (ukaVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final lka b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                lka lkaVar = this.b;
                switch (b) {
                    case 0:
                        uka ukaVar2 = lkaVar.c.y;
                        ika ikaVar = ukaVar2.S;
                        if (!ikaVar.a) {
                            ika ikaVar2 = ukaVar2.Q;
                            if (ikaVar2 != null) {
                                ikaVar.a = true;
                                ikaVar2.a = true;
                            } else {
                                ikaVar.a = true;
                            }
                            ukaVar2.g(true);
                            ukaVar2.e();
                            ukaVar2.R.a(ukaVar2);
                        }
                        lka lkaVar2 = ukaVar2.f;
                        if (lkaVar2 != null) {
                            lkaVar2.a();
                            return;
                        }
                        return;
                    default:
                        uka ukaVar3 = lkaVar.c.y;
                        ika ikaVar3 = ukaVar3.S;
                        if (ikaVar3.a) {
                            ika ikaVar4 = ukaVar3.Q;
                            if (ikaVar4 != null) {
                                ikaVar3.a = false;
                                ikaVar4.a = false;
                            } else {
                                ikaVar3.a = false;
                            }
                            ukaVar3.g(true);
                            ukaVar3.e();
                            ukaVar3.R.a(ukaVar3);
                        }
                        lka lkaVar3 = ukaVar3.f;
                        if (lkaVar3 != null) {
                            lkaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(j6c.B8, ukaVar.s, mkaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, zdf.o(-1, 8));
        if (z) {
            i4 = 2131744023;
        } else {
            i4 = 2131743966;
        }
        String M0 = on6.M0(i4, null);
        y93 y93Var = ukaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        m7c.X(textView, j6c.d5, y93Var);
        textView.setPadding(cm.M(13.0f), cm.M(8.0f), cm.M(13.0f), cm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(cm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, zdf.o(-1, -2));
    }
}
