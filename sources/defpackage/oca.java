package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class oca extends i9 {
    public final pca c;

    public oca(pca pcaVar, Context context, s83 s83Var) {
        super(context, s83Var, false);
        this.c = pcaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(hp2.f(0.18f, -16777216, -1));
        pca pcaVar = this.c;
        xca xcaVar = pcaVar.y;
        wca wcaVar = xcaVar.F;
        if (wcaVar != null && wcaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231930;
        } else if (xcaVar.P.a) {
            i = 2131231925;
        } else {
            i = 2131231924;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744923;
        } else {
            i2 = 2131744924;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, hi6.M0(i2, null), false, xcaVar.s);
        if (!xcaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final oca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oca ocaVar = this.b;
                switch (b) {
                    case 0:
                        xca xcaVar2 = ocaVar.c.y;
                        lca lcaVar = xcaVar2.P;
                        if (!lcaVar.a) {
                            lca lcaVar2 = xcaVar2.N;
                            if (lcaVar2 != null) {
                                lcaVar.a = true;
                                lcaVar2.a = true;
                            } else {
                                lcaVar.a = true;
                            }
                            xcaVar2.g(true);
                            xcaVar2.e();
                            xcaVar2.O.a(xcaVar2);
                        }
                        oca ocaVar2 = xcaVar2.f;
                        if (ocaVar2 != null) {
                            ocaVar2.a();
                            return;
                        }
                        return;
                    default:
                        xca xcaVar3 = ocaVar.c.y;
                        lca lcaVar3 = xcaVar3.P;
                        if (lcaVar3.a) {
                            lca lcaVar4 = xcaVar3.N;
                            if (lcaVar4 != null) {
                                lcaVar3.a = false;
                                lcaVar4.a = false;
                            } else {
                                lcaVar3.a = false;
                            }
                            xcaVar3.g(true);
                            xcaVar3.e();
                            xcaVar3.O.a(xcaVar3);
                        }
                        oca ocaVar3 = xcaVar3.f;
                        if (ocaVar3 != null) {
                            ocaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!xcaVar.P.a) {
            i3 = 2131231928;
        } else {
            i3 = 2131231927;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, hi6.M0(2131744922, null), false, xcaVar.s);
        if (xcaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final oca b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                oca ocaVar = this.b;
                switch (b) {
                    case 0:
                        xca xcaVar2 = ocaVar.c.y;
                        lca lcaVar = xcaVar2.P;
                        if (!lcaVar.a) {
                            lca lcaVar2 = xcaVar2.N;
                            if (lcaVar2 != null) {
                                lcaVar.a = true;
                                lcaVar2.a = true;
                            } else {
                                lcaVar.a = true;
                            }
                            xcaVar2.g(true);
                            xcaVar2.e();
                            xcaVar2.O.a(xcaVar2);
                        }
                        oca ocaVar2 = xcaVar2.f;
                        if (ocaVar2 != null) {
                            ocaVar2.a();
                            return;
                        }
                        return;
                    default:
                        xca xcaVar3 = ocaVar.c.y;
                        lca lcaVar3 = xcaVar3.P;
                        if (lcaVar3.a) {
                            lca lcaVar4 = xcaVar3.N;
                            if (lcaVar4 != null) {
                                lcaVar3.a = false;
                                lcaVar4.a = false;
                            } else {
                                lcaVar3.a = false;
                            }
                            xcaVar3.g(true);
                            xcaVar3.e();
                            xcaVar3.O.a(xcaVar3);
                        }
                        oca ocaVar3 = xcaVar3.f;
                        if (ocaVar3 != null) {
                            ocaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(cyb.B8, xcaVar.s, pcaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, h3f.o(-1, 8));
        if (z) {
            i4 = 2131744059;
        } else {
            i4 = 2131744002;
        }
        String M0 = hi6.M0(i4, null);
        s83 s83Var = xcaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        ezb.X(textView, cyb.d5, s83Var);
        textView.setPadding(bm.M(13.0f), bm.M(8.0f), bm.M(13.0f), bm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(bm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, h3f.o(-1, -2));
    }
}
