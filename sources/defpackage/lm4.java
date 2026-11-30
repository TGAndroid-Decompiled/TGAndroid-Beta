package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lm4 implements Runnable {
    public final byte a;
    public final Object b;

    public lm4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        p35 p35Var = (p35) this.b;
        synchronized (p35Var) {
            if (p35Var.a) {
                return;
            }
            p35Var.a = true;
            Runnable runnable = p35Var.b;
            if (runnable != null) {
                runnable.run();
                p35Var.b = null;
            }
        }
    }

    private final void b() {
        r35 r35Var = (r35) this.b;
        synchronized (r35Var) {
            if (r35Var.a) {
                return;
            }
            r35Var.a = true;
            Runnable runnable = r35Var.b;
            if (runnable != null) {
                runnable.run();
                r35Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((mm4) this.b).invalidate();
                return;
            case 1:
                um4 um4Var = (um4) ((v33) this.b).b;
                um4Var.j.invalidate();
                um4Var.k.requestLayout();
                return;
            case 2:
                ((rm4) this.b).invalidate();
                return;
            case 3:
                gn4 gn4Var = (gn4) ((ld) this.b).b;
                gn4Var.k();
                gn4Var.j();
                return;
            case 4:
                gn4 gn4Var2 = ((cn4) this.b).b;
                gn4Var2.c.dismiss();
                gn4Var2.f.removeAllViews();
                return;
            case 5:
                ((cn4) this.b).b.c.dismiss();
                return;
            case 6:
                to4 to4Var = (to4) this.b;
                synchronized (to4Var.c) {
                    if (to4Var.h != null) {
                        try {
                            ep4 d = to4Var.d();
                            int i = d.e;
                            if (i == 2) {
                                synchronized (to4Var.c) {
                                }
                            }
                            if (i == 0) {
                                int i2 = e4c.a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                Context context = to4Var.a;
                                ep4[] ep4VarArr = {d};
                                o4f o4fVar = jac.a;
                                o3f.a("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface b = jac.a.b(context, ep4VarArr, 0);
                                    Trace.endSection();
                                    MappedByteBuffer d2 = r4f.d(to4Var.a, d.a);
                                    if (d2 != null && b != null) {
                                        try {
                                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                            hba hbaVar = new hba(b, pwe.a(d2));
                                            Trace.endSection();
                                            synchronized (to4Var.c) {
                                                ome omeVar = to4Var.h;
                                                if (omeVar != null) {
                                                    omeVar.b(hbaVar);
                                                }
                                            }
                                            to4Var.a();
                                            return;
                                        } catch (Throwable th) {
                                            int i3 = e4c.a;
                                            throw th;
                                        }
                                    }
                                    throw new RuntimeException("Unable to open file.");
                                } finally {
                                    Trace.endSection();
                                }
                            }
                            throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                        } catch (Throwable th2) {
                            synchronized (to4Var.c) {
                                ome omeVar2 = to4Var.h;
                                if (omeVar2 != null) {
                                    omeVar2.a(th2);
                                }
                                to4Var.a();
                                return;
                            }
                        }
                    }
                    return;
                }
            case 7:
                Iterator it = ((hr4) this.b).n.iterator();
                if (!it.hasNext()) {
                    return;
                }
                throw uv6.l(it);
            case 8:
                ((pu4) this.b).b(null);
                return;
            case 9:
                ((su4) this.b).E();
                return;
            case 10:
                RecyclerView recyclerView = (RecyclerView) this.b;
                if (recyclerView.getAdapter() != null) {
                    recyclerView.getAdapter().f();
                    return;
                }
                return;
            case 11:
                qw4 qw4Var = ((pw4) this.b).r;
                on8 on8Var = new on8(qw4Var.r1, qw4Var.a, null, null, null, qw4Var.J0);
                on8Var.E2 = true;
                on8Var.X1 = true;
                qw4Var.r1.showDialog(on8Var);
                return;
            case 12:
                ww4 ww4Var = (ww4) this.b;
                Drawable drawable = ww4Var.Q;
                if (drawable != null && !ww4Var.b0) {
                    drawable.setAlpha(255);
                }
                ww4Var.a.setAlpha(1.0f);
                if (ww4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ww4Var.getParent()).removeView(ww4Var);
                }
                Runnable runnable = ww4Var.R;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 13:
                EditTextBoldCursor editTextBoldCursor = ((lx4) this.b).r1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 14:
                ccc cccVar = ((vy4) this.b).T1;
                if (cccVar != null) {
                    cccVar.O(false);
                    return;
                }
                return;
            case 15:
                ((my4) this.b).c();
                return;
            case 16:
                ((sy4) this.b).invalidateSelf();
                return;
            case 17:
                uy4 uy4Var = (uy4) this.b;
                m2b m2bVar = uy4Var.e;
                if (m2bVar != null) {
                    m2bVar.d();
                    uy4Var.invalidateSelf();
                    return;
                }
                return;
            case 18:
                ((x05) this.b).k();
                return;
            case 19:
                a();
                return;
            case 20:
                ((z35) this.b).close();
                return;
            case 21:
                b();
                return;
            case 22:
                m45 m45Var = (m45) this.b;
                m45Var.c("AUTH_CANCELED");
                m45Var.e();
                if (qqe.b == m45Var) {
                    qqe.b = null;
                    return;
                }
                return;
            case 23:
                ((dm7) this.b).dismiss();
                return;
            case 24:
                o65 o65Var = (o65) this.b;
                o65Var.b.g3.O(true);
                o65Var.X(true);
                return;
            case 25:
                s95 s95Var = (s95) this.b;
                ha5 ha5Var = s95Var.f;
                f85 f85Var = ha5Var.l1;
                io5 io5Var = s95Var.d;
                if (io5Var != null) {
                    f85Var.L0 = io5Var;
                    f85Var.r1 = null;
                    f85Var.s1 = null;
                    s95Var.d = null;
                }
                TLRPC.Chat M0 = ce7.s1(ha5Var.n1.a).M0(Long.valueOf(-s95Var.e));
                io5 a = io5.a(0, M0);
                io5 a2 = io5.a(1, M0);
                if (io5.e(s95Var.b) == null) {
                    a2 = io5.e(s95Var.c);
                }
                f85Var.setCreateThumbFromParent(false);
                f85Var.H(null, a, a2, true);
                s95Var.c = null;
                s95Var.b = null;
                gl.W3(ha5Var.J1);
                s95Var.a(1.0f);
                return;
            case 26:
                sb sbVar = ((v95) this.b).g;
                if (sbVar != null) {
                    sbVar.invalidate();
                    return;
                }
                return;
            case 27:
                ((ja5) this.b).invalidate();
                return;
            case 28:
                ta5 ta5Var = (ta5) this.b;
                GroupCallMessage groupCallMessage = ta5Var.I;
                if (groupCallMessage != null) {
                    ta5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    ta5Var.b.a(ta5Var.I.isSendError(), true);
                    return;
                }
                return;
            default:
                ((hb5) this.b).requestLayout();
                return;
        }
    }
}
