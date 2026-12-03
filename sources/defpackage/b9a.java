package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class b9a extends f9 {
    public final c9a c;

    public b9a(c9a c9aVar, Context context, x73 x73Var) {
        super(context, x73Var, false);
        this.c = c9aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(mo2.f(0.18f, -16777216, -1));
        c9a c9aVar = this.c;
        k9a k9aVar = c9aVar.y;
        j9a j9aVar = k9aVar.F;
        if (j9aVar != null && j9aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (k9aVar.P.a) {
            i = 2131231924;
        } else {
            i = 2131231923;
        }
        int i5 = i;
        if (z) {
            i2 = 2131745002;
        } else {
            i2 = 2131745003;
        }
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, qf6.M0(i2, null), false, k9aVar.s);
        if (!k9aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final b9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b9a b9aVar = this.b;
                switch (b) {
                    case 0:
                        k9a k9aVar2 = b9aVar.c.y;
                        y8a y8aVar = k9aVar2.P;
                        if (!y8aVar.a) {
                            y8a y8aVar2 = k9aVar2.N;
                            if (y8aVar2 != null) {
                                y8aVar.a = true;
                                y8aVar2.a = true;
                            } else {
                                y8aVar.a = true;
                            }
                            k9aVar2.g(true);
                            k9aVar2.e();
                            k9aVar2.O.a(k9aVar2);
                        }
                        b9a b9aVar2 = k9aVar2.f;
                        if (b9aVar2 != null) {
                            b9aVar2.a();
                            return;
                        }
                        return;
                    default:
                        k9a k9aVar3 = b9aVar.c.y;
                        y8a y8aVar3 = k9aVar3.P;
                        if (y8aVar3.a) {
                            y8a y8aVar4 = k9aVar3.N;
                            if (y8aVar4 != null) {
                                y8aVar3.a = false;
                                y8aVar4.a = false;
                            } else {
                                y8aVar3.a = false;
                            }
                            k9aVar3.g(true);
                            k9aVar3.e();
                            k9aVar3.O.a(k9aVar3);
                        }
                        b9a b9aVar3 = k9aVar3.f;
                        if (b9aVar3 != null) {
                            b9aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!k9aVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, qf6.M0(2131745001, null), false, k9aVar.s);
        if (k9aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final b9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b9a b9aVar = this.b;
                switch (b) {
                    case 0:
                        k9a k9aVar2 = b9aVar.c.y;
                        y8a y8aVar = k9aVar2.P;
                        if (!y8aVar.a) {
                            y8a y8aVar2 = k9aVar2.N;
                            if (y8aVar2 != null) {
                                y8aVar.a = true;
                                y8aVar2.a = true;
                            } else {
                                y8aVar.a = true;
                            }
                            k9aVar2.g(true);
                            k9aVar2.e();
                            k9aVar2.O.a(k9aVar2);
                        }
                        b9a b9aVar2 = k9aVar2.f;
                        if (b9aVar2 != null) {
                            b9aVar2.a();
                            return;
                        }
                        return;
                    default:
                        k9a k9aVar3 = b9aVar.c.y;
                        y8a y8aVar3 = k9aVar3.P;
                        if (y8aVar3.a) {
                            y8a y8aVar4 = k9aVar3.N;
                            if (y8aVar4 != null) {
                                y8aVar3.a = false;
                                y8aVar4.a = false;
                            } else {
                                y8aVar3.a = false;
                            }
                            k9aVar3.g(true);
                            k9aVar3.e();
                            k9aVar3.O.a(k9aVar3);
                        }
                        b9a b9aVar3 = k9aVar3.f;
                        if (b9aVar3 != null) {
                            b9aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(wtb.H8, k9aVar.s, c9aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
        if (z) {
            i4 = 2131744140;
        } else {
            i4 = 2131744083;
        }
        String M0 = qf6.M0(i4, null);
        x73 x73Var = k9aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        uub.X(textView, wtb.j5, x73Var);
        textView.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(pl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, sye.o(-1, -2));
    }
}
