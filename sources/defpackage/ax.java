package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.o;
public final class ax implements Runnable {
    public final byte a;
    public final o b;

    public ax(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void run() {
        ArticleViewer$WindowView articleViewer$WindowView;
        cpb cpbVar;
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (oVar.L0 && (articleViewer$WindowView = oVar.g0) != null) {
                    oVar.L0 = false;
                    if (oVar.b != null) {
                        try {
                            articleViewer$WindowView.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        oVar.X(((qob) oVar.b.i).b);
                        oVar.b = null;
                        oVar.d = null;
                        View view = oVar.f;
                        if (view != null) {
                            view.invalidate();
                            return;
                        }
                        return;
                    }
                    View view2 = oVar.f;
                    if (view2 != null && oVar.Q0.e0(view2)) {
                        if (oVar.f.getTag() != null && oVar.f.getTag() == "bottomSheet" && (cpbVar = oVar.R0) != null) {
                            cpbVar.k0();
                        } else {
                            oVar.Q0.k0();
                        }
                        if (oVar.Q0.w()) {
                            try {
                                oVar.g0.performHapticFeedback(0, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    } else if (oVar.d != null && oVar.f != null) {
                        try {
                            oVar.g0.performHapticFeedback(0, 2);
                        } catch (Exception unused3) {
                        }
                        int[] iArr = new int[2];
                        oVar.f.getLocationInWindow(iArr);
                        int L = (iArr[1] + oVar.e) - hm.L(54.0f);
                        if (L < 0) {
                            L = 0;
                        }
                        oVar.f.invalidate();
                        oVar.h = true;
                        View view3 = oVar.f;
                        m8 m8Var = oVar.I;
                        if (m8Var != null && m8Var.isShowing()) {
                            oVar.I.d(true);
                        } else {
                            if (oVar.C0 == null) {
                                oVar.E0 = new Rect();
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(oVar.M, null);
                                oVar.C0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
                                oVar.C0.setBackgroundDrawable(oVar.M.getResources().getDrawable(2131231786));
                                oVar.C0.setAnimationEnabled(false);
                                oVar.C0.setOnTouchListener(new a7(oVar, (byte) 1));
                                oVar.C0.setDispatchKeyEventListener(new xt(oVar));
                                oVar.C0.setShownFromBottom(false);
                                TextView textView = new TextView(oVar.M);
                                oVar.D0 = textView;
                                int i = brb.i6;
                                hg0 f0 = brb.f0(brb.w0(null, i, false), 2, -1);
                                wrb M = asb.M(i);
                                textView.setBackground(f0);
                                asb.j(textView, f0, null, M, null);
                                oVar.D0.setGravity(16);
                                oVar.D0.setPadding(hm.L(20.0f), 0, hm.L(20.0f), 0);
                                oVar.D0.setTextSize(1, 15.0f);
                                oVar.D0.setTypeface(hm.o());
                                oVar.D0.setText(nd6.M0(2131751700, null).toUpperCase());
                                oVar.D0.setOnClickListener(new wt(oVar, (byte) 5));
                                oVar.C0.addView(oVar.D0, dve.c(48.0f, -2));
                                m8 m8Var2 = new m8(oVar.C0, -2, -2);
                                oVar.I = m8Var2;
                                m8Var2.b = false;
                                m8Var2.setAnimationStyle(2131755192);
                                oVar.I.setOutsideTouchable(true);
                                oVar.I.setClippingEnabled(true);
                                oVar.I.setInputMethodMode(2);
                                oVar.I.setSoftInputMode(0);
                                oVar.I.getContentView().setFocusableInTouchMode(true);
                                oVar.I.setOnDismissListener(new x6(oVar, (byte) 1));
                            }
                            asb.X(oVar.D0, brb.E8, null);
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = oVar.C0;
                            if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                                asb.h(brb.G8, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            }
                            oVar.C0.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
                            oVar.I.setFocusable(true);
                            oVar.I.showAtLocation(view3, 48, 0, L);
                            oVar.I.h();
                        }
                        oVar.v0[0].b.setLayoutFrozen(true);
                        oVar.v0[0].b.setLayoutFrozen(false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ax axVar = oVar.M0;
                if (axVar == null) {
                    axVar = new ax(oVar, (byte) 0);
                    oVar.M0 = axVar;
                }
                ArticleViewer$WindowView articleViewer$WindowView2 = oVar.g0;
                if (articleViewer$WindowView2 != null) {
                    articleViewer$WindowView2.postDelayed(axVar, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                    return;
                }
                return;
        }
    }
}
