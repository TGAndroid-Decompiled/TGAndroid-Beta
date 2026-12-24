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
public class lib {
    public int A;
    public boolean D;
    public final boolean E;
    public float G;
    public b61 H;
    public k0c J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public float P;
    public c7b Q;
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

    public lib(k0c k0cVar, boolean z) {
        this.E = z;
        this.J = k0cVar;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        TLRPC.TL_recentStory tL_recentStory;
        TLRPC.TL_recentStory tL_recentStory2;
        TLRPC.User user;
        TLRPC.TL_recentStory tL_recentStory3;
        boolean z;
        TLRPC.TL_recentStory tL_recentStory4;
        this.R = view;
        yhb Q1 = pk7.u1(znc.t0).Q1();
        boolean z2 = false;
        if (motionEvent.getAction() == 0) {
            if (this.F.contains(motionEvent.getX(), motionEvent.getY())) {
                int i = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                int i2 = znc.t0;
                TLRPC.Chat chat = null;
                if (i > 0) {
                    user = pk7.u1(i2).Z1(Long.valueOf(this.x));
                } else {
                    chat = pk7.u1(i2).M0(Long.valueOf(-this.x));
                    user = null;
                }
                if (c(chat, user)) {
                    z = true;
                } else if (this.r) {
                    z = !Q1.h.isEmpty();
                } else {
                    int i3 = (this.x > 0L ? 1 : (this.x == 0L ? 0 : -1));
                    int i4 = znc.t0;
                    if (i3 <= 0 ? pk7.u1(i4).Q1().J(this.x) || (chat != null && !chat.stories_unavailable && (tL_recentStory3 = chat.stories_max_id) != null && tL_recentStory3.max_id > 0) : pk7.u1(i4).Q1().J(this.x) || (user != null && !user.stories_unavailable && (tL_recentStory4 = user.stories_max_id) != null && tL_recentStory4.max_id > 0)) {
                        z2 = true;
                    }
                    z = z2;
                }
                if (this.x != znc.h(znc.t0).n && z) {
                    b61 b61Var = this.H;
                    if (b61Var == null) {
                        this.H = new b61(view, 1.5f, 5.0f);
                    } else {
                        b61Var.a = view;
                    }
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    this.H.c(true);
                    this.N = true;
                    this.O = motionEvent.getX();
                    this.P = motionEvent.getY();
                    if (this.I) {
                        c7b c7bVar = this.Q;
                        if (c7bVar != null) {
                            bm.r(c7bVar);
                        }
                        c7b c7bVar2 = new c7b(this, view, (byte) 27);
                        this.Q = c7bVar2;
                        bm.h3(c7bVar2, ViewConfiguration.getLongPressTimeout());
                    }
                }
                return this.N;
            }
        }
        if (motionEvent.getAction() == 2 && this.N) {
            if (Math.abs(this.O - motionEvent.getX()) > bm.e || Math.abs(this.P - motionEvent.getY()) > bm.e) {
                b61 b61Var2 = this.H;
                if (b61Var2 != null) {
                    b61Var2.a = view;
                    b61Var2.c(false);
                }
                c7b c7bVar3 = this.Q;
                if (c7bVar3 != null) {
                    bm.r(c7bVar3);
                }
                view.getParent().requestDisallowInterceptTouchEvent(false);
                this.N = false;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            b61 b61Var3 = this.H;
            if (b61Var3 != null) {
                b61Var3.a = view;
                b61Var3.c(false);
            }
            if (this.N && motionEvent.getAction() == 1 && !d(this.x)) {
                pk7 u1 = pk7.u1(znc.t0);
                yhb Q12 = u1.Q1();
                if (this.r) {
                    f(0L);
                } else if (this.x != znc.h(znc.t0).e()) {
                    boolean J = Q12.J(this.x);
                    long j = this.x;
                    if (J) {
                        f(j);
                    } else if (j > 0) {
                        TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
                        if (Z1 != null && !Z1.stories_unavailable && (tL_recentStory2 = Z1.stories_max_id) != null && tL_recentStory2.max_id > 0) {
                            new nib().a(this.x, view, this);
                        }
                    } else {
                        TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
                        if (M0 != null && !M0.stories_unavailable && (tL_recentStory = M0.stories_max_id) != null && tL_recentStory.max_id > 0) {
                            new nib().a(this.x, view, this);
                        }
                    }
                }
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(false);
            }
            this.N = false;
            c7b c7bVar4 = this.Q;
            if (c7bVar4 != null) {
                bm.r(c7bVar4);
            }
        }
        return this.N;
    }

    public final float b() {
        b61 b61Var = this.H;
        if (b61Var == null) {
            return 1.0f;
        }
        return b61Var.a(0.08f);
    }

    public boolean c(TLRPC.Chat chat, TLRPC.User user) {
        return false;
    }

    public boolean d(long j) {
        return false;
    }

    public void f(long j) {
        gib gibVar;
        e R = LaunchActivity.R();
        if (R != null && this.R != null) {
            R.getOrCreateStoryViewer().getClass();
            ViewParent parent = this.R.getParent();
            if (parent instanceof RecyclerView) {
                gibVar = gib.a((bi9) parent);
            } else {
                gibVar = null;
            }
            R.getOrCreateStoryViewer().H(R.getContext(), j, gibVar);
        }
    }

    public final void g() {
        this.H = null;
        this.N = false;
    }

    public void e() {
    }
}
