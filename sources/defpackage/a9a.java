package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class a9a extends f9 {
    public final b9a c;

    public a9a(b9a b9aVar, Context context, w73 w73Var) {
        super(context, w73Var, false);
        this.c = b9aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(lo2.f(0.18f, -16777216, -1));
        b9a b9aVar = this.c;
        j9a j9aVar = b9aVar.y;
        i9a i9aVar = j9aVar.F;
        if (i9aVar != null && i9aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (j9aVar.P.a) {
            i = 2131231924;
        } else {
            i = 2131231923;
        }
        int i5 = i;
        if (z) {
            i2 = 2131745004;
        } else {
            i2 = 2131745005;
        }
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, of6.M0(i2, null), false, j9aVar.s);
        if (!j9aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final a9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a9a a9aVar = this.b;
                switch (b) {
                    case 0:
                        j9a j9aVar2 = a9aVar.c.y;
                        x8a x8aVar = j9aVar2.P;
                        if (!x8aVar.a) {
                            x8a x8aVar2 = j9aVar2.N;
                            if (x8aVar2 != null) {
                                x8aVar.a = true;
                                x8aVar2.a = true;
                            } else {
                                x8aVar.a = true;
                            }
                            j9aVar2.g(true);
                            j9aVar2.e();
                            j9aVar2.O.a(j9aVar2);
                        }
                        a9a a9aVar2 = j9aVar2.f;
                        if (a9aVar2 != null) {
                            a9aVar2.a();
                            return;
                        }
                        return;
                    default:
                        j9a j9aVar3 = a9aVar.c.y;
                        x8a x8aVar3 = j9aVar3.P;
                        if (x8aVar3.a) {
                            x8a x8aVar4 = j9aVar3.N;
                            if (x8aVar4 != null) {
                                x8aVar3.a = false;
                                x8aVar4.a = false;
                            } else {
                                x8aVar3.a = false;
                            }
                            j9aVar3.g(true);
                            j9aVar3.e();
                            j9aVar3.O.a(j9aVar3);
                        }
                        a9a a9aVar3 = j9aVar3.f;
                        if (a9aVar3 != null) {
                            a9aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!j9aVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, of6.M0(2131745003, null), false, j9aVar.s);
        if (j9aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final a9a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a9a a9aVar = this.b;
                switch (b) {
                    case 0:
                        j9a j9aVar2 = a9aVar.c.y;
                        x8a x8aVar = j9aVar2.P;
                        if (!x8aVar.a) {
                            x8a x8aVar2 = j9aVar2.N;
                            if (x8aVar2 != null) {
                                x8aVar.a = true;
                                x8aVar2.a = true;
                            } else {
                                x8aVar.a = true;
                            }
                            j9aVar2.g(true);
                            j9aVar2.e();
                            j9aVar2.O.a(j9aVar2);
                        }
                        a9a a9aVar2 = j9aVar2.f;
                        if (a9aVar2 != null) {
                            a9aVar2.a();
                            return;
                        }
                        return;
                    default:
                        j9a j9aVar3 = a9aVar.c.y;
                        x8a x8aVar3 = j9aVar3.P;
                        if (x8aVar3.a) {
                            x8a x8aVar4 = j9aVar3.N;
                            if (x8aVar4 != null) {
                                x8aVar3.a = false;
                                x8aVar4.a = false;
                            } else {
                                x8aVar3.a = false;
                            }
                            j9aVar3.g(true);
                            j9aVar3.e();
                            j9aVar3.O.a(j9aVar3);
                        }
                        a9a a9aVar3 = j9aVar3.f;
                        if (a9aVar3 != null) {
                            a9aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(wtb.H8, j9aVar.s, b9aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, sye.o(-1, 8));
        if (z) {
            i4 = 2131744142;
        } else {
            i4 = 2131744085;
        }
        String M0 = of6.M0(i4, null);
        w73 w73Var = j9aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        uub.X(textView, wtb.j5, w73Var);
        textView.setPadding(ol.M(13.0f), ol.M(8.0f), ol.M(13.0f), ol.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(ol.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, sye.o(-1, -2));
    }
}
