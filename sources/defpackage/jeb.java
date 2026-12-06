package defpackage;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class jeb {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public z51 H;
    public nvb J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public geb Q;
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

    public jeb(nvb nvbVar, boolean z) {
        this.E = z;
        this.J = nvbVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        TLRPC.User user;
        TLRPC.TL_recentStory tL_recentStory3;
        boolean z;
        TLRPC.TL_recentStory tL_recentStory4;
        this.R = view;
        vdb O1 = qh7.s1(uic.t0).O1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = uic.t0;
                TLRPC.Chat chat = null;
                if (i > 0) {
                    user = qh7.s1(i2).X1(Long.valueOf(this.x));
                } else {
                    chat = qh7.s1(i2).M0(Long.valueOf(-this.x));
                    user = null;
                }
                if (c(chat, user)) {
                    z = true;
                } else if (this.r) {
                    z = !O1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = uic.t0;
                    if (i3 <= 0 ? qh7.s1(i4).O1().J(this.x) || (chat != null && !chat.stories_unavailable && (tL_recentStory3 = chat.stories_max_id) != null && tL_recentStory3.max_id > 0) : qh7.s1(i4).O1().J(this.x) || (user != null && !user.stories_unavailable && (tL_recentStory4 = user.stories_max_id) != null && tL_recentStory4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != uic.h(uic.t0).n && z) {
                    z51 z51Var = this.H;
                    if (z51Var == null) {
                        this.H = new z51(view, 1.5f, 5.0f);
                    } else {
                        z51Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        geb gebVar = this.Q;
                        if (gebVar != null) {
                            ul.r(gebVar);
                        }
                        geb gebVar2 = new geb(this, view, (byte) 6);
                        this.Q = gebVar2;
                        ul.f3(gebVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > ul.e || Math.abs(this.P - motionEvent.getY()) > ul.e) {
                z51 z51Var2 = this.H;
                if (z51Var2 != null) {
                    z51Var2.a = view;
                    z51Var2.c(false);
                }
                geb gebVar3 = this.Q;
                if (gebVar3 != null) {
                    ul.r(gebVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            z51 z51Var3 = this.H;
            if (z51Var3 != null) {
                z51Var3.a = view;
                z51Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                qh7 s1 = qh7.s1(uic.t0);
                vdb O12 = s1.O1();
                if (this.r) {
                    f(0L);
                } else if (this.x != uic.h(uic.t0).e()) {
                    boolean J = O12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        TLRPC.User X1 = s1.X1(Long.valueOf(j));
                        if (X1 != null && !X1.stories_unavailable && (tL_recentStory2 = X1.stories_max_id) != null && tL_recentStory2.max_id > 0) {
                            new leb().a(this.x, view, this);
                        }
                    } else {
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                        if (M0 != null && !M0.stories_unavailable && (tL_recentStory = M0.stories_max_id) != null && tL_recentStory.max_id > 0) {
                            new leb().a(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            geb gebVar4 = this.Q;
            if (gebVar4 != null) {
                ul.r(gebVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        z51 z51Var = this.H;
        if (z51Var == null) {
            return 1.0f;
        }
        return z51Var.a(0.08f);
    }

    public boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        deb debVar;
        e Q = LaunchActivity.Q();
        if (Q != null && this.R != null) {
            Q.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                debVar = deb.a((ce9) parent);
            } else {
                debVar = null;
            }
            Q.getOrCreateStoryViewer().H(Q.getContext(), j, debVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
