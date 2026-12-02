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
public class kcb {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public t51 H;
    public stb J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public p2b Q;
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

    public kcb(stb stbVar, boolean z) {
        this.E = z;
        this.J = stbVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        TLRPC.User user;
        TLRPC.TL_recentStory tL_recentStory3;
        boolean z;
        TLRPC.TL_recentStory tL_recentStory4;
        this.R = view;
        xbb O1 = zg7.s1(ygc.t0).O1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = ygc.t0;
                TLRPC.Chat chat = null;
                if (i > 0) {
                    user = zg7.s1(i2).X1(Long.valueOf(this.x));
                } else {
                    chat = zg7.s1(i2).M0(Long.valueOf(-this.x));
                    user = null;
                }
                if (c(chat, user)) {
                    z = true;
                } else if (this.r) {
                    z = !O1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = ygc.t0;
                    if (i3 <= 0 ? zg7.s1(i4).O1().J(this.x) || (chat != null && !chat.stories_unavailable && (tL_recentStory3 = chat.stories_max_id) != null && tL_recentStory3.max_id > 0) : zg7.s1(i4).O1().J(this.x) || (user != null && !user.stories_unavailable && (tL_recentStory4 = user.stories_max_id) != null && tL_recentStory4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != ygc.h(ygc.t0).n && z) {
                    t51 t51Var = this.H;
                    if (t51Var == null) {
                        this.H = new t51(view, 1.5f, 5.0f);
                    } else {
                        t51Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        p2b p2bVar = this.Q;
                        if (p2bVar != null) {
                            ol.r(p2bVar);
                        }
                        p2b p2bVar2 = new p2b(this, view, (byte) 25);
                        this.Q = p2bVar2;
                        ol.e3(p2bVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > ol.e || Math.abs(this.P - motionEvent.getY()) > ol.e) {
                t51 t51Var2 = this.H;
                if (t51Var2 != null) {
                    t51Var2.a = view;
                    t51Var2.c(false);
                }
                p2b p2bVar3 = this.Q;
                if (p2bVar3 != null) {
                    ol.r(p2bVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            t51 t51Var3 = this.H;
            if (t51Var3 != null) {
                t51Var3.a = view;
                t51Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                zg7 s1 = zg7.s1(ygc.t0);
                xbb O12 = s1.O1();
                if (this.r) {
                    f(0L);
                } else if (this.x != ygc.h(ygc.t0).e()) {
                    boolean J = O12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        TLRPC.User X1 = s1.X1(Long.valueOf(j));
                        if (X1 != null && !X1.stories_unavailable && (tL_recentStory2 = X1.stories_max_id) != null && tL_recentStory2.max_id > 0) {
                            new mcb().a(this.x, view, this);
                        }
                    } else {
                        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                        if (M0 != null && !M0.stories_unavailable && (tL_recentStory = M0.stories_max_id) != null && tL_recentStory.max_id > 0) {
                            new mcb().a(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            p2b p2bVar4 = this.Q;
            if (p2bVar4 != null) {
                ol.r(p2bVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        t51 t51Var = this.H;
        if (t51Var == null) {
            return 1.0f;
        }
        return t51Var.a(0.08f);
    }

    public boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        fcb fcbVar;
        e Q = LaunchActivity.Q();
        if (Q != null && this.R != null) {
            Q.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                fcbVar = fcb.a((mc9) parent);
            } else {
                fcbVar = null;
            }
            Q.getOrCreateStoryViewer().H(Q.getContext(), j, fcbVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
