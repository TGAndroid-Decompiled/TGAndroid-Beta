package defpackage;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class f9b {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public a61 H;
    public wue J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public q8b Q;
    public View R;
    public int c;
    public e0d d;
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

    public f9b(wue wueVar, boolean z) {
        this.E = z;
        this.J = wueVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        grc grcVar;
        grc grcVar2;
        s8d s8dVar;
        grc grcVar3;
        boolean z;
        grc grcVar4;
        this.R = view;
        t8b S1 = gg7.w1(zhf.w0).S1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = zhf.w0;
                iqb iqbVar = null;
                if (i > 0) {
                    s8dVar = gg7.w1(i2).b2(Long.valueOf(this.x));
                } else {
                    iqbVar = gg7.w1(i2).O0(Long.valueOf(-this.x));
                    s8dVar = null;
                }
                if (c(iqbVar, s8dVar)) {
                    z = true;
                } else if (this.r) {
                    z = !S1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = zhf.w0;
                    if (i3 <= 0 ? gg7.w1(i4).S1().J(this.x) || (iqbVar != null && !iqbVar.stories_unavailable && (grcVar3 = iqbVar.stories_max_id) != null && grcVar3.max_id > 0) : gg7.w1(i4).S1().J(this.x) || (s8dVar != null && !s8dVar.stories_unavailable && (grcVar4 = s8dVar.stories_max_id) != null && grcVar4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != zhf.h(zhf.w0).n && z) {
                    a61 a61Var = this.H;
                    if (a61Var == null) {
                        this.H = new a61(view, 1.5f, 5.0f);
                    } else {
                        a61Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        q8b q8bVar = this.Q;
                        if (q8bVar != null) {
                            pm.r(q8bVar);
                        }
                        q8b q8bVar2 = new q8b(this, view, (byte) 11);
                        this.Q = q8bVar2;
                        pm.i3(q8bVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > pm.e || Math.abs(this.P - motionEvent.getY()) > pm.e) {
                a61 a61Var2 = this.H;
                if (a61Var2 != null) {
                    a61Var2.a = view;
                    a61Var2.c(false);
                }
                q8b q8bVar3 = this.Q;
                if (q8bVar3 != null) {
                    pm.r(q8bVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            a61 a61Var3 = this.H;
            if (a61Var3 != null) {
                a61Var3.a = view;
                a61Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                gg7 w1 = gg7.w1(zhf.w0);
                t8b S12 = w1.S1();
                if (this.r) {
                    f(0L);
                } else if (this.x != zhf.h(zhf.w0).e()) {
                    boolean J = S12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        s8d b2 = w1.b2(Long.valueOf(j));
                        if (b2 != null && !b2.stories_unavailable && (grcVar2 = b2.stories_max_id) != null && grcVar2.max_id > 0) {
                            new pe((byte) 19).P(this.x, view, this);
                        }
                    } else {
                        iqb O0 = w1.O0(Long.valueOf(-j));
                        if (O0 != null && !O0.stories_unavailable && (grcVar = O0.stories_max_id) != null && grcVar.max_id > 0) {
                            new pe((byte) 19).P(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            q8b q8bVar4 = this.Q;
            if (q8bVar4 != null) {
                pm.r(q8bVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        a61 a61Var = this.H;
        if (a61Var == null) {
            return 1.0f;
        }
        return a61Var.a(0.08f);
    }

    public boolean c(iqb iqbVar, s8d s8dVar) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        b9b b9bVar;
        e R = LaunchActivity.R();
        if (R != null && this.R != null) {
            R.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                b9bVar = b9b.a((rb9) parent);
            } else {
                b9bVar = null;
            }
            R.getOrCreateStoryViewer().H(R.getContext(), j, b9bVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
