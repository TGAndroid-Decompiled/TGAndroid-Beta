package defpackage;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class qeb {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public l61 H;
    public wie J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public oeb Q;
    public View R;
    public int c;
    public TL_stories.StoryItem d;
    public boolean l;
    public boolean m;
    public byte n;
    public boolean o;
    public boolean p;
    public int q;
    public boolean r;
    public long s;
    public float t;
    public boolean v;
    public boolean w;
    public long x;
    public int y;
    public int z;
    public boolean a = true;
    public boolean b = true;
    public float e = 1.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public float i = 0.0f;
    public float j = 0.0f;
    public boolean k = true;
    public float u = 1.0f;
    public float B = 1.0f;
    public boolean C = false;
    public final RectF F = new RectF();
    public boolean I = false;

    public qeb(wie wieVar, boolean z) {
        this.E = z;
        this.J = wieVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        llc llcVar;
        llc llcVar2;
        qzc qzcVar;
        llc llcVar3;
        boolean z;
        llc llcVar4;
        this.R = view;
        deb S1 = gj7.w1(b6f.w0).S1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = b6f.w0;
                tub tubVar = null;
                if (i > 0) {
                    qzcVar = gj7.w1(i2).b2(Long.valueOf(this.x));
                } else {
                    tubVar = gj7.w1(i2).O0(Long.valueOf(-this.x));
                    qzcVar = null;
                }
                if (c(tubVar, qzcVar)) {
                    z = true;
                } else if (this.r) {
                    z = !S1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = b6f.w0;
                    if (i3 <= 0 ? gj7.w1(i4).S1().J(this.x) || (tubVar != null && !tubVar.stories_unavailable && (llcVar3 = tubVar.stories_max_id) != null && llcVar3.max_id > 0) : gj7.w1(i4).S1().J(this.x) || (qzcVar != null && !qzcVar.stories_unavailable && (llcVar4 = qzcVar.stories_max_id) != null && llcVar4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != b6f.h(b6f.w0).n && z) {
                    l61 l61Var = this.H;
                    if (l61Var == null) {
                        this.H = new l61(view, 1.5f, 5.0f);
                    } else {
                        l61Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        oeb oebVar = this.Q;
                        if (oebVar != null) {
                            nm.r(oebVar);
                        }
                        oeb oebVar2 = new oeb(this, view, (byte) 6);
                        this.Q = oebVar2;
                        nm.i3(oebVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > nm.e || Math.abs(this.P - motionEvent.getY()) > nm.e) {
                l61 l61Var2 = this.H;
                if (l61Var2 != null) {
                    l61Var2.a = view;
                    l61Var2.c(false);
                }
                oeb oebVar3 = this.Q;
                if (oebVar3 != null) {
                    nm.r(oebVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            l61 l61Var3 = this.H;
            if (l61Var3 != null) {
                l61Var3.a = view;
                l61Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                gj7 w1 = gj7.w1(b6f.w0);
                deb S12 = w1.S1();
                if (this.r) {
                    f(0L);
                } else if (this.x != b6f.h(b6f.w0).e()) {
                    boolean J = S12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        qzc b2 = w1.b2(Long.valueOf(j));
                        if (b2 != null && !b2.stories_unavailable && (llcVar2 = b2.stories_max_id) != null && llcVar2.max_id > 0) {
                            new seb().a(this.x, view, this);
                        }
                    } else {
                        tub O0 = w1.O0(Long.valueOf(-j));
                        if (O0 != null && !O0.stories_unavailable && (llcVar = O0.stories_max_id) != null && llcVar.max_id > 0) {
                            new seb().a(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            oeb oebVar4 = this.Q;
            if (oebVar4 != null) {
                nm.r(oebVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        l61 l61Var = this.H;
        if (l61Var == null) {
            return 1.0f;
        }
        return l61Var.a(0.08f);
    }

    public boolean c(tub tubVar, qzc qzcVar) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        leb lebVar;
        e R = LaunchActivity.R();
        if (R != null && this.R != null) {
            R.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                lebVar = leb.a((kf9) parent);
            } else {
                lebVar = null;
            }
            R.getOrCreateStoryViewer().H(R.getContext(), j, lebVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
