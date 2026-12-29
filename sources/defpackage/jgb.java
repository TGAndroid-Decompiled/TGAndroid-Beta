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
public class jgb {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public m61 H;
    public ule J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public ufb Q;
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

    public jgb(ule uleVar, boolean z) {
        this.E = z;
        this.J = uleVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        doc docVar;
        doc docVar2;
        k2d k2dVar;
        doc docVar3;
        boolean z;
        doc docVar4;
        this.R = view;
        xfb S1 = mk7.w1(t9f.w0).S1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = t9f.w0;
                bxb bxbVar = null;
                if (i > 0) {
                    k2dVar = mk7.w1(i2).b2(Long.valueOf(this.x));
                } else {
                    bxbVar = mk7.w1(i2).O0(Long.valueOf(-this.x));
                    k2dVar = null;
                }
                if (c(bxbVar, k2dVar)) {
                    z = true;
                } else if (this.r) {
                    z = !S1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = t9f.w0;
                    if (i3 <= 0 ? mk7.w1(i4).S1().J(this.x) || (bxbVar != null && !bxbVar.stories_unavailable && (docVar3 = bxbVar.stories_max_id) != null && docVar3.max_id > 0) : mk7.w1(i4).S1().J(this.x) || (k2dVar != null && !k2dVar.stories_unavailable && (docVar4 = k2dVar.stories_max_id) != null && docVar4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != t9f.h(t9f.w0).n && z) {
                    m61 m61Var = this.H;
                    if (m61Var == null) {
                        this.H = new m61(view, 1.5f, 5.0f);
                    } else {
                        m61Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        ufb ufbVar = this.Q;
                        if (ufbVar != null) {
                            nm.r(ufbVar);
                        }
                        ufb ufbVar2 = new ufb(this, view, (byte) 11);
                        this.Q = ufbVar2;
                        nm.i3(ufbVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > nm.e || Math.abs(this.P - motionEvent.getY()) > nm.e) {
                m61 m61Var2 = this.H;
                if (m61Var2 != null) {
                    m61Var2.a = view;
                    m61Var2.c(false);
                }
                ufb ufbVar3 = this.Q;
                if (ufbVar3 != null) {
                    nm.r(ufbVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            m61 m61Var3 = this.H;
            if (m61Var3 != null) {
                m61Var3.a = view;
                m61Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                mk7 w1 = mk7.w1(t9f.w0);
                xfb S12 = w1.S1();
                if (this.r) {
                    f(0L);
                } else if (this.x != t9f.h(t9f.w0).e()) {
                    boolean J = S12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        k2d b2 = w1.b2(Long.valueOf(j));
                        if (b2 != null && !b2.stories_unavailable && (docVar2 = b2.stories_max_id) != null && docVar2.max_id > 0) {
                            new lgb().a(this.x, view, this);
                        }
                    } else {
                        bxb O0 = w1.O0(Long.valueOf(-j));
                        if (O0 != null && !O0.stories_unavailable && (docVar = O0.stories_max_id) != null && docVar.max_id > 0) {
                            new lgb().a(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            ufb ufbVar4 = this.Q;
            if (ufbVar4 != null) {
                nm.r(ufbVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        m61 m61Var = this.H;
        if (m61Var == null) {
            return 1.0f;
        }
        return m61Var.a(0.08f);
    }

    public boolean c(bxb bxbVar, k2d k2dVar) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        fgb fgbVar;
        e R = LaunchActivity.R();
        if (R != null && this.R != null) {
            R.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                fgbVar = fgb.a((ch9) parent);
            } else {
                fgbVar = null;
            }
            R.getOrCreateStoryViewer().H(R.getContext(), j, fgbVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
