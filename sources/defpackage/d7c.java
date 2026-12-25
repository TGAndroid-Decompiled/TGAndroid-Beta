package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.StateSet;
import android.view.View;
import j$.util.Objects;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getTheme;
import org.telegram.tlgen.TLMethod_account_getThemes;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.Components.r;
import org.telegram.ui.LaunchActivity;
public abstract class d7c {
    public static int A;
    public static TextPaint A0;
    public static boolean A1;
    public static TextPaint A2;
    public static Drawable A3;
    public static final int A5;
    public static final int A6;
    public static final int A7;
    public static final int A8;
    public static final int A9;
    public static final int Aa;
    public static final int Ab;
    public static final int Ac;
    public static final int Ad;
    public static final int Ae;
    public static final int Af;
    public static final int Ag;
    public static final int Ah;
    public static final int Ai;
    public static final int Aj;
    public static final int Ak;
    public static final int Al;
    public static final Paint Am;
    public static int B;
    public static TextPaint B0;
    public static int B1;
    public static TextPaint B2;
    public static Drawable B3;
    public static final int B5;
    public static final int B6;
    public static final int B7;
    public static final int B8;
    public static final int B9;
    public static final int Ba;
    public static final int Bb;
    public static final int Bc;
    public static final int Bd;
    public static final int Be;
    public static final int Bf;
    public static final int Bg;
    public static final int Bh;
    public static final int Bi;
    public static final int Bj;
    public static final int Bk;
    public static final int Bl;
    public static final Paint Bm;
    public static TextPaint[] C0;
    public static int C1;
    public static TextPaint C2;
    public static Drawable C3;
    public static final int C5;
    public static final int C6;
    public static final int C7;
    public static final int C8;
    public static final int C9;
    public static final int Ca;
    public static final int Cb;
    public static final int Cc;
    public static final int Cd;
    public static final int Ce;
    public static final int Cf;
    public static final int Cg;
    public static final int Ch;
    public static final int Ci;
    public static final int Cj;
    public static final int Ck;
    public static final int Cl;
    public static TextPaint D0;
    public static long D1;
    public static TextPaint D2;
    public static Drawable D3;
    public static final int D5;
    public static final int D6;
    public static final int D7;
    public static final int D8;
    public static final int D9;
    public static final int Da;
    public static final int Db;
    public static final int Dc;
    public static final int Dd;
    public static final int De;
    public static final int Df;
    public static final int Dg;
    public static final int Dh;
    public static final int Di;
    public static final int Dj;
    public static final int Dk;
    public static final int Dl;
    public static TextPaint[] E0;
    public static boolean E1;
    public static TextPaint E2;
    public static Drawable E3;
    public static final int E5;
    public static final int E6;
    public static final int E7;
    public static final int E8;
    public static final int E9;
    public static final int Ea;
    public static final int Eb;
    public static final int Ec;
    public static final int Ed;
    public static final int Ee;
    public static final int Ef;
    public static final int Eg;
    public static final int Eh;
    public static final int Ei;
    public static final int Ej;
    public static final int Ek;
    public static final int El;
    public static final ArrayList F;
    public static TextPaint F0;
    public static vi9 F1;
    public static TextPaint F2;
    public static Drawable F3;
    public static final int F5;
    public static final int F6;
    public static final int F7;
    public static final int F8;
    public static final int F9;
    public static final int Fa;
    public static final int Fb;
    public static final int Fc;
    public static final int Fd;
    public static final int Fe;
    public static final int Ff;
    public static final int Fg;
    public static final int Fh;
    public static final int Fi;
    public static final int Fj;
    public static final int Fk;
    public static final int Fl;
    public static final ArrayList G;
    public static TextPaint G0;
    public static vi9 G1;
    public static TextPaint G2;
    public static Drawable G3;
    public static final int G5;
    public static final int G6;
    public static final int G7;
    public static final int G8;
    public static final int G9;
    public static final int Ga;
    public static final int Gb;
    public static final int Gc;
    public static final int Gd;
    public static final int Ge;
    public static final int Gf;
    public static final int Gg;
    public static final int Gh;
    public static final int Gi;
    public static final int Gj;
    public static final int Gk;
    public static final int Gl;
    public static final HashMap H;
    public static TextPaint H0;
    public static vi9 H1;
    public static TextPaint H2;
    public static Drawable H3;
    public static final int H5;
    public static final int H6;
    public static final int H7;
    public static final int H8;
    public static final int H9;
    public static final int Ha;
    public static final int Hb;
    public static final int Hc;
    public static final int Hd;
    public static final int He;
    public static final int Hf;
    public static final int Hg;
    public static final int Hh;
    public static final int Hi;
    public static final int Hj;
    public static final int Hk;
    public static final int Hl;
    public static c7c I;
    public static TextPaint I0;
    public static vi9 I1;
    public static TextPaint I2;
    public static Drawable I3;
    public static Drawable I4;
    public static final int I5;
    public static final int I6;
    public static final int I7;
    public static final int I8;
    public static final int I9;
    public static final int Ia;
    public static final int Ib;
    public static final int Ic;
    public static final int Id;
    public static final int Ie;
    public static final int If;
    public static final int Ig;
    public static final int Ih;
    public static final int Ii;
    public static final int Ij;
    public static final int Ik;
    public static final int Il;
    public static c7c J;
    public static TextPaint J0;
    public static vi9 J1;
    public static TextPaint J2;
    public static Drawable J3;
    public static Drawable J4;
    public static final int J5;
    public static final int J6;
    public static final int J7;
    public static final int J8;
    public static final int J9;
    public static final int Ja;
    public static final int Jb;
    public static final int Jc;
    public static final int Jd;
    public static final int Je;
    public static final int Jf;
    public static final int Jg;
    public static final int Jh;
    public static final int Ji;
    public static final int Jj;
    public static final int Jk;
    public static final int Jl;
    public static c7c K;
    public static TextPaint K0;
    public static vi9 K1;
    public static TextPaint K2;
    public static Drawable K3;
    public static Drawable K4;
    public static final int K5;
    public static final int K6;
    public static final int K7;
    public static final int K8;
    public static final int K9;
    public static final int Ka;
    public static final int Kb;
    public static final int Kc;
    public static final int Kd;
    public static final int Ke;
    public static final int Kf;
    public static final int Kg;
    public static final int Kh;
    public static final int Ki;
    public static final int Kj;
    public static final int Kk;
    public static final int Kl;
    public static final c7c L;
    public static TextPaint L0;
    public static vi9 L1;
    public static TextPaint L2;
    public static Drawable L3;
    public static Drawable L4;
    public static final int L5;
    public static final int L6;
    public static final int L7;
    public static final int L8;
    public static final int L9;
    public static final int La;
    public static final int Lb;
    public static final int Lc;
    public static final int Ld;
    public static final int Le;
    public static final int Lf;
    public static final int Lg;
    public static final int Lh;
    public static final int Li;
    public static final int Lj;
    public static final int Lk;
    public static final int Ll;
    public static c7c M;
    public static TextPaint M0;
    public static vi9 M1;
    public static TextPaint M2;
    public static Drawable M3;
    public static final int M5;
    public static final int M6;
    public static final int M7;
    public static final int M8;
    public static final int M9;
    public static final int Ma;
    public static final int Mb;
    public static final int Mc;
    public static final int Md;
    public static final int Me;
    public static final int Mf;
    public static final int Mg;
    public static final int Mh;
    public static final int Mi;
    public static final int Mj;
    public static final int Mk;
    public static final int Ml;
    public static boolean N;
    public static TextPaint N0;
    public static TextPaint N1;
    public static TextPaint N2;
    public static Drawable N3;
    public static final int N5;
    public static final int N6;
    public static final int N7;
    public static final int N8;
    public static final int N9;
    public static final int Na;
    public static final int Nb;
    public static final int Nc;
    public static final int Nd;
    public static final int Ne;
    public static final int Nf;
    public static final int Ng;
    public static final int Nh;
    public static final int Ni;
    public static final int Nj;
    public static final int Nk;
    public static final int Nl;
    public static boolean O;
    public static TextPaint O0;
    public static Drawable O1;
    public static TextPaint O2;
    public static Drawable O3;
    public static final int O5;
    public static final int O6;
    public static final int O7;
    public static final int O8;
    public static final int O9;
    public static final int Oa;
    public static final int Ob;
    public static final int Oc;
    public static final int Od;
    public static final int Oe;
    public static final int Of;
    public static final int Og;
    public static final int Oh;
    public static final int Oi;
    public static final int Oj;
    public static final int Ok;
    public static final int Ol;
    public static boolean P;
    public static Drawable P0;
    public static Drawable P1;
    public static TextPaint P2;
    public static Drawable P3;
    public static Drawable P4;
    public static final int P5;
    public static final int P6;
    public static final int P7;
    public static final int P8;
    public static final int P9;
    public static final int Pa;
    public static final int Pb;
    public static final int Pc;
    public static final int Pd;
    public static final int Pe;
    public static final int Pf;
    public static final int Pg;
    public static final int Ph;
    public static final int Pi;
    public static final int Pj;
    public static final int Pk;
    public static final int Pl;
    public static boolean Q;
    public static Drawable Q0;
    public static Paint Q1;
    public static TextPaint Q2;
    public static Drawable Q3;
    public static Drawable Q4;
    public static final int Q5;
    public static final int Q6;
    public static final int Q7;
    public static final int Q8;
    public static final int Q9;
    public static final int Qa;
    public static final int Qb;
    public static final int Qc;
    public static final int Qd;
    public static final int Qe;
    public static final int Qf;
    public static final int Qg;
    public static final int Qh;
    public static final int Qi;
    public static final int Qj;
    public static final int Qk;
    public static final int Ql;
    public static boolean R;
    public static Drawable R0;
    public static Paint R1;
    public static TextPaint R2;
    public static Drawable R3;
    public static Drawable R4;
    public static final int R5;
    public static final int R6;
    public static final int R7;
    public static final int R8;
    public static final int R9;
    public static final int Ra;
    public static final int Rb;
    public static final int Rc;
    public static final int Rd;
    public static final int Re;
    public static final int Rf;
    public static final int Rg;
    public static final int Rh;
    public static final int Ri;
    public static final int Rj;
    public static final int Rk;
    public static final int Rl;
    public static int S;
    public static Drawable S0;
    public static Paint S1;
    public static TextPaint S2;
    public static Drawable S3;
    public static Drawable S4;
    public static final int S5;
    public static final int S6;
    public static final int S7;
    public static final int S8;
    public static final int S9;
    public static final int Sa;
    public static final int Sb;
    public static final int Sc;
    public static final int Sd;
    public static final int Se;
    public static final int Sf;
    public static final int Sg;
    public static final int Sh;
    public static final int Si;
    public static final int Sj;
    public static final int Sk;
    public static final int Sl;
    public static int T;
    public static Drawable T0;
    public static Paint T1;
    public static TextPaint T2;
    public static Drawable T3;
    public static final int T5;
    public static final int T6;
    public static final int T7;
    public static final int T8;
    public static final int T9;
    public static final int Ta;
    public static final int Tb;
    public static final int Tc;
    public static final int Td;
    public static final int Te;
    public static final int Tf;
    public static final int Tg;
    public static final int Th;
    public static final int Ti;
    public static final int Tj;
    public static final int Tk;
    public static final int Tl;
    public static long U;
    public static pv7 U0;
    public static Paint U1;
    public static TextPaint U2;
    public static Drawable U3;
    public static final int U5;
    public static final int U6;
    public static final int U7;
    public static final int U8;
    public static final int U9;
    public static final int Ua;
    public static final int Ub;
    public static final int Uc;
    public static final int Ud;
    public static final int Ue;
    public static final int Uf;
    public static final int Ug;
    public static final int Uh;
    public static final int Ui;
    public static final int Uj;
    public static final int Uk;
    public static final int Ul;
    public static boolean V;
    public static Drawable V0;
    public static Paint V1;
    public static TextPaint V2;
    public static Drawable V3;
    public static Drawable V4;
    public static final int V5;
    public static final int V6;
    public static final int V7;
    public static final int V8;
    public static final int V9;
    public static final int Va;
    public static final int Vb;
    public static final int Vc;
    public static final int Vd;
    public static final int Ve;
    public static final int Vf;
    public static final int Vg;
    public static final int Vh;
    public static final int Vi;
    public static final int Vj;
    public static final int Vk;
    public static final HashMap Vl;
    public static int W;
    public static Drawable W0;
    public static Paint W1;
    public static TextPaint W2;
    public static Drawable W3;
    public static Drawable W4;
    public static final int W5;
    public static final int W6;
    public static final int W7;
    public static final int W8;
    public static final int W9;
    public static final int Wa;
    public static final int Wb;
    public static final int Wc;
    public static final int Wd;
    public static final int We;
    public static final int Wf;
    public static final int Wg;
    public static final int Wh;
    public static final int Wi;
    public static final int Wj;
    public static final int Wk;
    public static final HashMap Wl;
    public static Drawable X0;
    public static Paint X1;
    public static TextPaint X2;
    public static Drawable X3;
    public static i70 X4;
    public static final int X5;
    public static final int X6;
    public static final int X7;
    public static final int X8;
    public static final int X9;
    public static final int Xa;
    public static final int Xb;
    public static final int Xc;
    public static final int Xd;
    public static final int Xe;
    public static final int Xf;
    public static final int Xg;
    public static final int Xh;
    public static final int Xi;
    public static final int Xj;
    public static final int Xk;
    public static final HashMap Xl;
    public static int Y;
    public static Drawable Y0;
    public static Paint Y1;
    public static TextPaint Y2;
    public static Drawable Y3;
    public static HashMap Y4;
    public static final int Y5;
    public static final int Y6;
    public static final int Y7;
    public static final int Y8;
    public static final int Y9;
    public static final int Ya;
    public static final int Yb;
    public static final int Yc;
    public static final int Yd;
    public static final int Ye;
    public static final int Yf;
    public static final int Yg;
    public static final int Yh;
    public static final int Yi;
    public static final int Yj;
    public static final int Yk;
    public static final HashMap Yl;
    public static int Z;
    public static Drawable Z0;
    public static Paint Z1;
    public static TextPaint Z2;
    public static Drawable Z3;
    public static final int Z4;
    public static final int Z5;
    public static final int Z6;
    public static final int Z7;
    public static final int Z8;
    public static final int Z9;
    public static final int Za;
    public static final int Zb;
    public static final int Zc;
    public static final int Zd;
    public static final int Ze;
    public static final int Zf;
    public static final int Zg;
    public static final int Zh;
    public static final int Zi;
    public static final int Zj;
    public static final int Zk;
    public static final int[] Zl;
    public static int a0;
    public static Drawable a1;
    public static Paint a2;
    public static TextPaint a3;
    public static Drawable a4;
    public static final int a5;
    public static final int a6;
    public static final int a7;
    public static final int a8;
    public static final int a9;
    public static final int aa;
    public static final int ab;
    public static final int ac;
    public static final int ad;
    public static final int ae;
    public static final int af;
    public static final int ag;
    public static final int ah;
    public static final int ai;
    public static final int aj;
    public static final int ak;
    public static final int al;
    public static final SparseIntArray am;
    public static boolean b;
    public static Drawable b0;
    public static Drawable b1;
    public static Paint b2;
    public static Drawable b3;
    public static Drawable b4;
    public static final int b5;
    public static final int b6;
    public static final int b7;
    public static final int b8;
    public static final int b9;
    public static final int ba;
    public static final int bb;
    public static final int bc;
    public static final int bd;
    public static final int be;
    public static final int bf;
    public static final int bg;
    public static final int bh;
    public static final int bi;
    public static final int bj;
    public static final int bk;
    public static final int bl;
    public static final HashSet bm;
    public static Drawable c0;
    public static Drawable c1;
    public static Paint c2;
    public static Drawable c3;
    public static Drawable c4;
    public static final int c5;
    public static final int c6;
    public static final int c7;
    public static final int c8;
    public static final int c9;
    public static final int ca;
    public static final int cb;
    public static final int cc;
    public static final int cd;
    public static final int ce;
    public static final int cf;
    public static final int cg;
    public static final int ch;
    public static final int ci;
    public static final int cj;
    public static final int ck;
    public static final int cl;
    public static SparseIntArray cm;
    public static i47 d;
    public static int d0;
    public static cba d1;
    public static Paint d2;
    public static Drawable d3;
    public static Drawable d4;
    public static final int d5;
    public static final int d6;
    public static final int d7;
    public static final int d8;
    public static final int d9;
    public static final int da;
    public static final int db;
    public static final int dc;
    public static final int dd;
    public static final int de;
    public static final int df;
    public static final int dg;
    public static final int dh;
    public static final int di;
    public static final int dj;
    public static final int dk;
    public static final int dl;
    public static SparseIntArray dm;
    public static SensorManager e;
    public static String e0;
    public static cba e1;
    public static Paint e2;
    public static h6a e3;
    public static Drawable e4;
    public static final int e5;
    public static final int e6;
    public static final int e7;
    public static final int e8;
    public static final int e9;
    public static final int ea;
    public static final int eb;
    public static final int ec;
    public static final int ed;
    public static final int ee;
    public static final int ef;
    public static final int eg;
    public static final int eh;
    public static final int ei;
    public static final int ej;
    public static final int ek;
    public static final int el;
    public static SparseIntArray em;
    public static Sensor f;
    public static boolean f0;
    public static cba f1;
    public static Paint f2;
    public static Drawable f3;
    public static Drawable f4;
    public static final int f5;
    public static final int f6;
    public static final int f7;
    public static final int f8;
    public static final int f9;
    public static final int fa;
    public static final int fb;
    public static final int fc;
    public static final int fd;
    public static final int fe;
    public static final int ff;
    public static final int fg;
    public static final int fh;
    public static final int fi;
    public static final int fj;
    public static final int fk;
    public static final int fl;
    public static boolean fm;
    public static boolean g;
    public static boolean g0;
    public static Drawable g1;
    public static Paint g2;
    public static qg7 g3;
    public static Drawable g4;
    public static final int g5;
    public static final int g6;
    public static final int g7;
    public static final int g8;
    public static final int g9;
    public static final int ga;
    public static final int gb;
    public static final int gc;
    public static final int gd;
    public static final int ge;
    public static final int gf;
    public static final int gg;
    public static final int gh;
    public static final int gi;
    public static final int gj;
    public static final int gk;
    public static final int gl;
    public static final ThreadLocal gm;
    public static Paint h0;
    public static Drawable h1;
    public static Paint h2;
    public static qg7 h3;
    public static Drawable h4;
    public static final int h5;
    public static final int h6;
    public static final int h7;
    public static final int h8;
    public static final int h9;
    public static final int ha;
    public static final int hb;
    public static final int hc;
    public static final int hd;
    public static final int he;
    public static final int hf;
    public static final int hg;
    public static final int hh;
    public static final int hi;
    public static final int hj;
    public static final int hk;
    public static final int hl;
    public static final ThreadLocal hm;
    public static long i;
    public static Paint i0;
    public static Drawable i1;
    public static TextPaint i2;
    public static qg7 i3;
    public static Drawable i4;
    public static final int i5;
    public static final int i6;
    public static final int i7;
    public static final int i8;
    public static final int i9;
    public static final int ia;
    public static final int ib;
    public static final int ic;
    public static final int id;
    public static final int ie;
    public static final int ig;
    public static final int ih;
    public static final int ii;
    public static final int ij;
    public static final int ik;
    public static final int il;
    public static final ThreadLocal im;
    public static boolean j;
    public static Paint j0;
    public static Drawable j1;
    public static TextPaint j2;
    public static qg7 j3;
    public static Drawable j4;
    public static final int j5;
    public static final int j6;
    public static final int j7;
    public static final int[] j8;
    public static final int j9;
    public static final int ja;
    public static final int jb;
    public static final int jc;
    public static final int jd;
    public static final int je;
    public static final int jf;
    public static final int jg;
    public static final int jh;
    public static final int ji;
    public static final int jj;
    public static final int jk;
    public static final int jl;
    public static final ThreadLocal jm;
    public static boolean k;
    public static Paint k0;
    public static Drawable k1;
    public static TextPaint k2;
    public static qg7 k3;
    public static Drawable k4;
    public static final int k5;
    public static final int k6;
    public static final int k7;
    public static final int[] k8;
    public static final int k9;
    public static final int ka;
    public static final int kb;
    public static final int kc;
    public static final int kd;
    public static final int ke;
    public static final int kf;
    public static final int kg;
    public static final int kh;
    public static final int ki;
    public static final int kj;
    public static final int[] kk;
    public static final int kl;
    public static final ThreadLocal km;
    public static Paint l0;
    public static Drawable l1;
    public static TextPaint l2;
    public static qg7 l3;
    public static Drawable l4;
    public static final int l5;
    public static final int l6;
    public static final int l7;
    public static final int[] l8;
    public static final int l9;
    public static final int la;
    public static final int lb;
    public static final int lc;
    public static final int ld;
    public static final int le;
    public static final int lf;
    public static final int lg;
    public static final int lh;
    public static final int li;
    public static final int lj;
    public static final int lk;
    public static final int ll;
    public static r lm;
    public static Paint m0;
    public static Drawable m1;
    public static TextPaint m2;
    public static qg7 m3;
    public static Drawable m4;
    public static final int m5;
    public static final int m6;
    public static final int m7;
    public static final int m8;
    public static final int m9;
    public static final int ma;
    public static final int mb;
    public static final int mc;
    public static final int md;
    public static final int me;
    public static final int mf;
    public static final int mg;
    public static final int mh;
    public static final int mi;
    public static final int mj;
    public static final int mk;
    public static final int ml;
    public static l7g mm;
    public static Paint n0;
    public static Drawable n1;
    public static TextPaint n2;
    public static qg7 n3;
    public static Drawable n4;
    public static final int n5;
    public static final int n6;
    public static final int n7;
    public static final int n8;
    public static final int n9;
    public static final int na;
    public static final int nb;
    public static final int nc;
    public static final int nd;
    public static final int ne;
    public static final int nf;
    public static final int ng;
    public static final int nh;
    public static final int ni;
    public static final int nj;
    public static final int nk;
    public static final int nl;
    public static Method nm;
    public static int o;
    public static Drawable o1;
    public static TextPaint o2;
    public static Drawable o4;
    public static final int o5;
    public static final int o6;
    public static final int o7;
    public static final int o8;
    public static final int o9;
    public static final int oa;
    public static final int ob;
    public static final int oc;
    public static final int od;
    public static final int oe;
    public static final int of;
    public static final int og;
    public static final int oh;
    public static final int oi;
    public static final int oj;
    public static final int ok;
    public static final int ol;
    public static int om;
    public static boolean p;
    public static Drawable p0;
    public static Drawable p1;
    public static TextPaint p2;
    public static PorterDuffColorFilter p3;
    public static Drawable p4;
    public static final int p5;
    public static final int p6;
    public static final int p7;
    public static final int p8;
    public static final int p9;
    public static final int pa;
    public static final int pb;
    public static final int pc;
    public static final int pd;
    public static final int pe;
    public static final int pf;
    public static final int pg;
    public static final int ph;
    public static final int pi;
    public static final int pj;
    public static final int pk;
    public static final int pl;
    public static float[] pm;
    public static float q;
    public static Paint q0;
    public static Drawable q1;
    public static TextPaint q2;
    public static PorterDuffColorFilter q3;
    public static Drawable q4;
    public static final int q5;
    public static final int q6;
    public static final int q7;
    public static final int q8;
    public static final int q9;
    public static final int qa;
    public static final int qb;
    public static final int qc;
    public static final int qd;
    public static final int qe;
    public static final int qf;
    public static final int qg;
    public static final int qh;
    public static final int qi;
    public static final int qj;
    public static final int qk;
    public static final int[] ql;
    public static final q6c qm;
    public static int r;
    public static Paint r0;
    public static Drawable r1;
    public static TextPaint r2;
    public static lh8 r3;
    public static Drawable r4;
    public static final int r5;
    public static final int r6;
    public static final int r7;
    public static final int r8;
    public static final int r9;
    public static final int ra;
    public static final int rb;
    public static final int rc;
    public static final int rd;
    public static final int re;
    public static final int rf;
    public static final int rg;
    public static final int rh;
    public static final int ri;
    public static final int rj;
    public static final int rk;
    public static final int rl;
    public static final int[] rm;
    public static int s;
    public static Paint s0;
    public static vi9 s1;
    public static TextPaint[] s2;
    public static Drawable s3;
    public static Drawable s4;
    public static final int s5;
    public static final int s6;
    public static final int s7;
    public static final int s8;
    public static final int s9;
    public static final int sa;
    public static final int sb;
    public static final int sc;
    public static final int sd;
    public static final int se;
    public static final int sf;
    public static final int sg;
    public static final int sh;
    public static final int si;
    public static final int sj;
    public static final int sk;
    public static final int sl;
    public static WeakReference sm;
    public static int t;
    public static Paint t0;
    public static vi9 t1;
    public static TextPaint t2;
    public static Drawable t3;
    public static Drawable t4;
    public static final int t5;
    public static final int t6;
    public static final int t7;
    public static final int t8;
    public static final int t9;
    public static final int ta;
    public static final int tb;
    public static final int tc;
    public static final int td;
    public static final int te;
    public static final int tf;
    public static final int tg;
    public static final int th;
    public static final int ti;
    public static final int tj;
    public static final int tk;
    public static final int tl;
    public static Bitmap tm;
    public static int u;
    public static Paint u0;
    public static vi9 u1;
    public static TextPaint u2;
    public static Drawable u3;
    public static Drawable u4;
    public static final int u5;
    public static final int u6;
    public static final int u7;
    public static final int u8;
    public static final int u9;
    public static final int ua;
    public static final int ub;
    public static final int uc;
    public static final int ud;
    public static final int ue;
    public static final int uf;
    public static final int ug;
    public static final int uh;
    public static final int ui;
    public static final int uj;
    public static final int uk;
    public static final int ul;
    public static int[] um;
    public static int v;
    public static Paint v0;
    public static vi9 v1;
    public static TextPaint v2;
    public static Drawable v3;
    public static Drawable v4;
    public static final int v5;
    public static final int v6;
    public static final int v7;
    public static final int v8;
    public static final int v9;
    public static final int va;
    public static final int vb;
    public static final int vc;
    public static final int vd;
    public static final int ve;
    public static final int vf;
    public static final int vg;
    public static final int vh;
    public static final int vi;
    public static final int vj;
    public static final int vk;
    public static final int vl;
    public static final HashSet vm;
    public static String w;
    public static Paint w0;
    public static vi9 w1;
    public static TextPaint w2;
    public static Drawable w3;
    public static Drawable w4;
    public static final int w5;
    public static final int w6;
    public static final int w7;
    public static final int w8;
    public static final int w9;
    public static final int wa;
    public static final int wb;
    public static final int wc;
    public static final int wd;
    public static final int we;
    public static final int wf;
    public static final int wg;
    public static final int wh;
    public static final int wi;
    public static final int wj;
    public static final int wk;
    public static final int wl;
    public static int wm;
    public static double x;
    public static Paint x0;
    public static vi9 x1;
    public static TextPaint x2;
    public static Drawable x3;
    public static Drawable x4;
    public static final int x5;
    public static final int x6;
    public static final int x7;
    public static final int x8;
    public static final int x9;
    public static final int xa;
    public static final int xb;
    public static final int xc;
    public static final int xd;
    public static final int xe;
    public static final int xf;
    public static final int xg;
    public static final int xh;
    public static final int xi;
    public static final int xj;
    public static final int xk;
    public static final int xl;
    public static final Paint xm;
    public static double y;
    public static TextPaint[] y0;
    public static boolean y1;
    public static TextPaint y2;
    public static pv7 y3;
    public static Drawable y4;
    public static final int y5;
    public static final int y6;
    public static final int y7;
    public static final int y8;
    public static final int y9;
    public static final int ya;
    public static final int yb;
    public static final int yc;
    public static final int yd;
    public static final int ye;
    public static final int yf;
    public static final int yg;
    public static final int yh;
    public static final int yi;
    public static final int yj;
    public static final int yk;
    public static final int yl;
    public static final Paint ym;
    public static TextPaint[] z0;
    public static boolean z1;
    public static TextPaint z2;
    public static Drawable z3;
    public static Drawable z4;
    public static final int z5;
    public static final int z6;
    public static final int z7;
    public static final int z8;
    public static final int z9;
    public static final int za;
    public static final int zb;
    public static final int zc;
    public static final int zd;
    public static final int ze;
    public static final int zf;
    public static final int zg;
    public static final int zh;
    public static final int zi;
    public static final int zj;
    public static final int zk;
    public static final int zl;
    public static final Paint zm;
    public static final int a = mr2.p(-16777216, 27);
    public static final Object c = new Object();
    public static float h = 1.0f;
    public static final rx l = new rx((byte) 11);
    public static final rx m = new rx((byte) 12);
    public static final byte n = 99;
    public static final Paint z = new Paint(1);
    public static final boolean[] C = new boolean[4];
    public static final int[] D = new int[4];
    public static final long[] E = new long[4];
    public static final mqa X = new mqa();
    public static final Drawable[] o0 = new Drawable[25];
    public static final tkb[] o3 = new tkb[6];
    public static final Drawable[] A4 = new Drawable[2];
    public static final Drawable[] B4 = new Drawable[2];
    public static final Drawable[] C4 = new Drawable[2];
    public static final Drawable[] D4 = new Drawable[2];
    public static final Drawable[] E4 = new Drawable[2];
    public static final Drawable[] F4 = new Drawable[2];
    public static final Drawable[] G4 = new Drawable[2];
    public static final Drawable[] H4 = new Drawable[2];
    public static final Drawable[] M4 = new Drawable[2];
    public static final Drawable[] N4 = new Drawable[2];
    public static final Drawable[][] O4 = (Drawable[][]) Array.newInstance(Drawable.class, 5, 2);
    public static Path[] T4 = new Path[2];
    public static Path[] U4 = new Path[3];

    static {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.<clinit>():void");
    }

    public static int A(float[] fArr, float[] fArr2, int i10, boolean z10, int i11) {
        int min;
        int min2;
        float[] fArr3 = pm;
        if (fArr3 == null) {
            fArr3 = new float[3];
            pm = fArr3;
        }
        Color.colorToHSV(i10, fArr3);
        int i12 = 0;
        float f10 = fArr3[0];
        float f11 = fArr[0];
        float f12 = f10 - f11;
        if (f12 <= 0.0f) {
            f12 = -f12;
        }
        float f13 = (f10 - f11) - 360.0f;
        if (f13 <= 0.0f) {
            f13 = -f13;
        }
        if (Math.min(f12, f13) > 30.0f) {
            return i11;
        }
        float min3 = Math.min((fArr3[1] * 1.5f) / fArr[1], 1.0f);
        fArr3[0] = (fArr3[0] + fArr2[0]) - fArr[0];
        fArr3[1] = (fArr3[1] * fArr2[1]) / fArr[1];
        fArr3[2] = (((min3 * fArr2[2]) / fArr[2]) + (1.0f - min3)) * fArr3[2];
        int HSVToColor = Color.HSVToColor(Color.alpha(i10), fArr3);
        float B10 = cn.B(i10);
        float B11 = cn.B(HSVToColor);
        if (z10) {
            if (B10 <= B11) {
                return HSVToColor;
            }
        } else if (B10 >= B11) {
            return HSVToColor;
        }
        float c10 = jz6.c(0.39999998f, B10, B11, 0.6f);
        int red = (int) (Color.red(HSVToColor) * c10);
        int green = (int) (Color.green(HSVToColor) * c10);
        int blue = (int) (Color.blue(HSVToColor) * c10);
        if (red < 0) {
            min = 0;
        } else {
            min = Math.min(red, 255);
        }
        if (green < 0) {
            min2 = 0;
        } else {
            min2 = Math.min(green, 255);
        }
        if (blue >= 0) {
            i12 = Math.min(blue, 255);
        }
        return Color.argb(Color.alpha(HSVToColor), min, min2, i12);
    }

    public static String A0() {
        c7c c7cVar = J;
        if (c7cVar == null) {
            return "";
        }
        String l10 = c7cVar.l();
        if (l10.toLowerCase().endsWith(".attheme")) {
            return l10.substring(0, l10.lastIndexOf(46));
        }
        return l10;
    }

    public static void A1(Drawable drawable, int i10, boolean z10) {
        Drawable drawable2;
        if (!(drawable instanceof qr2)) {
            return;
        }
        if (z10) {
            drawable2 = ((qr2) drawable).b;
        } else {
            drawable2 = ((qr2) drawable).a;
        }
        if (drawable2 instanceof ColorDrawable) {
            ((ColorDrawable) drawable2).setColor(i10);
        } else {
            drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static void B(boolean z10) {
        if (M == null && !N) {
            if (!z10 && T > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = elapsedRealtime - U;
                U = elapsedRealtime;
                int i10 = (int) (T - j10);
                T = i10;
                if (i10 > 0) {
                    return;
                }
            }
            boolean z11 = false;
            if (z10) {
                if (k) {
                    k = false;
                    cn.r(m);
                }
                if (j) {
                    j = false;
                    cn.r(l);
                }
            }
            x();
            int r12 = r1();
            if (r12 != 0) {
                if (r12 == 2) {
                    z11 = true;
                }
                l(z11);
            }
            if (z10) {
                i = 0L;
            }
        }
    }

    public static c7c B0() {
        c7c c7cVar = K;
        if (c7cVar != null) {
            return c7cVar;
        }
        return L;
    }

    public static void B1(int i10, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof tkb) {
            ((tkb) drawable).b(i10);
        } else if (drawable instanceof pv7) {
            ((pv7) drawable).a(i10);
        } else if (drawable instanceof ShapeDrawable) {
            ((ShapeDrawable) drawable).getPaint().setColor(i10);
        } else if (drawable instanceof cba) {
            ((cba) drawable).b(i10);
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
        }
    }

    public static void C(boolean z10) {
        c7c c7cVar;
        int i10;
        if (A == 0) {
            if (z10 || Math.abs((System.currentTimeMillis() / 1000) - B) >= 3600) {
                for (int i11 = 0; i11 < 2; i11++) {
                    if (i11 == 0) {
                        c7cVar = K;
                    } else {
                        c7cVar = J;
                    }
                    if (c7cVar != null && yuc.h(c7cVar.I).o()) {
                        b7c i12 = c7cVar.i(false);
                        TLRPC.TL_theme tL_theme = c7cVar.J;
                        if (tL_theme != null) {
                            i10 = c7cVar.I;
                        } else if (i12 != null && (tL_theme = i12.r) != null) {
                            i10 = yuc.w0;
                        }
                        if (tL_theme.document != null) {
                            A++;
                            TLMethod_account_getTheme tLMethod_account_getTheme = new TLMethod_account_getTheme();
                            tLMethod_account_getTheme.format = "android";
                            TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
                            tL_inputTheme.access_hash = tL_theme.access_hash;
                            tL_inputTheme.id = tL_theme.id;
                            tLMethod_account_getTheme.theme = tL_inputTheme;
                            ConnectionsManager.getInstance(i10).sendRequest(tLMethod_account_getTheme, new q39(i12, c7cVar, tL_theme, (byte) 27));
                        }
                    }
                }
            }
        }
    }

    public static int C0(int i10) {
        int indexOfKey = cm.indexOfKey(i10);
        if (indexOfKey < 0) {
            return 0;
        }
        int valueAt = cm.valueAt(indexOfKey);
        b7c i11 = I.i(false);
        if (i11 == null) {
            return 0;
        }
        float[] P02 = P0(1);
        float[] P03 = P0(2);
        Color.colorToHSV(I.b0, P02);
        Color.colorToHSV(i11.c, P03);
        return A(P02, P03, valueAt, I.o(), valueAt);
    }

    public static void C1(int i10, Drawable drawable) {
        B1(v0(null, i10, false), drawable);
    }

    public static void D(SparseIntArray sparseIntArray, c7c c7cVar) {
        if (c7cVar != null && c7cVar.n0 == -1) {
            int i10 = X5;
            if (mr2.h(mr2.f(0.5f, G0(sparseIntArray, i10), G0(sparseIntArray, i10))) < 0.5d) {
                c7cVar.n0 = 1;
            } else {
                c7cVar.n0 = 0;
            }
        }
    }

    public static int D0(int i10) {
        int i11 = Zl[i10];
        if (i11 == 0) {
            int i12 = am.get(i10, -1);
            if (i12 != -1) {
                return D0(i12);
            }
            if ((i10 < kb || i10 >= rb) && i10 != x9 && i10 != H9 && i10 != y9 && i10 != Ae && i10 != Be) {
                return -65536;
            }
            return 0;
        }
        return i11;
    }

    public static void D1(Drawable drawable, int i10, boolean z10) {
        Drawable O02;
        if (drawable instanceof StateListDrawable) {
            try {
                if (z10) {
                    O02 = O0(0, drawable);
                } else {
                    O02 = O0(1, drawable);
                }
                if (O02 instanceof ShapeDrawable) {
                    ((ShapeDrawable) O02).getPaint().setColor(i10);
                } else {
                    O02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static int E(int i10, z6c z6cVar) {
        if (h1(z6cVar)) {
            if (z6cVar != null) {
                if (!z6cVar.a()) {
                    return i10;
                }
            } else if (!I.o()) {
                return i10;
            }
            return mr2.p(mr2.f(0.025f, i10, u0(A6, z6cVar)), Color.alpha(i10));
        }
        return i10;
    }

    public static r E0() {
        r rVar = lm;
        if (rVar == null) {
            r rVar2 = new r();
            lm = rVar2;
            return rVar2;
        }
        return rVar;
    }

    public static void E1(k3a k3aVar, float f10, float f11, float f12, float f13) {
        if (k09.B(k3aVar)) {
            int numberOfLayers = k3aVar.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Drawable drawable = k3aVar.getDrawable(i10);
                if (drawable instanceof a7c) {
                    a7c a7cVar = (a7c) drawable;
                    float[] fArr = a7cVar.b;
                    float M10 = cn.M(f10);
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = cn.M(f11);
                    fArr[3] = M11;
                    fArr[2] = M11;
                    float M12 = cn.M(f12);
                    fArr[5] = M12;
                    fArr[4] = M12;
                    float M13 = cn.M(f13);
                    fArr[7] = M13;
                    fArr[6] = M13;
                    a7cVar.c = true;
                    a7cVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static defpackage.pq2 F(defpackage.c7c r18, defpackage.y6c r19, android.util.SparseIntArray r20, java.lang.String r21, java.lang.String r22, int r23, int r24, int r25, boolean r26, boolean r27, boolean r28, boolean r29, org.telegram.tgnet.TLRPC.Document r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.F(c7c, y6c, android.util.SparseIntArray, java.lang.String, java.lang.String, int, int, int, boolean, boolean, boolean, boolean, org.telegram.tgnet.TLRPC$Document, boolean):pq2");
    }

    public static int F0(int i10) {
        return v0(null, i10, true);
    }

    public static void F1(k3a k3aVar, int i10, int i11) {
        if (k09.B(k3aVar)) {
            int numberOfLayers = k3aVar.getNumberOfLayers();
            for (int i12 = 0; i12 < numberOfLayers; i12++) {
                Drawable drawable = k3aVar.getDrawable(i12);
                if (drawable instanceof a7c) {
                    a7c a7cVar = (a7c) drawable;
                    float f10 = i10;
                    float f11 = i11;
                    float[] fArr = a7cVar.b;
                    float M10 = cn.M(f10);
                    fArr[3] = M10;
                    fArr[2] = M10;
                    fArr[1] = M10;
                    fArr[0] = M10;
                    float M11 = cn.M(f11);
                    fArr[7] = M11;
                    fArr[6] = M11;
                    fArr[5] = M11;
                    fArr[4] = M11;
                    a7cVar.c = true;
                    a7cVar.invalidateSelf();
                    return;
                }
            }
        }
    }

    public static pq2 G(c7c c7cVar, SparseIntArray sparseIntArray, String str, int i10, boolean z10) {
        boolean z11;
        String str2;
        boolean z12;
        float f10;
        float f11;
        if (c7cVar.W && c7cVar.c0 == n) {
            z11 = true;
        } else {
            z11 = false;
        }
        b7c i11 = c7cVar.i(false);
        if (i11 != null) {
            str2 = i11.o;
        } else {
            str2 = null;
        }
        if (i11 != null && i11.q) {
            z12 = true;
        } else {
            z12 = false;
        }
        y6c y6cVar = c7cVar.m0;
        if (y6cVar != null) {
            f11 = y6cVar.k;
        } else if (i11 != null) {
            f11 = i11.p;
        } else {
            f10 = c7cVar.H;
            return F(c7cVar, y6cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
        }
        f10 = f11 * 100.0f;
        return F(c7cVar, y6cVar, sparseIntArray, str2, str, cm.get(a5, -1), (int) f10, i10, z11, false, false, z12, null, z10);
    }

    public static int G0(SparseIntArray sparseIntArray, int i10) {
        int indexOfKey = sparseIntArray.indexOfKey(i10);
        if (indexOfKey >= 0) {
            return sparseIntArray.valueAt(indexOfKey);
        }
        return Zl[i10];
    }

    public static boolean G1(Drawable drawable, int i10, boolean z10) {
        Drawable O02;
        boolean z11;
        boolean z12 = true;
        if (drawable instanceof StateListDrawable) {
            try {
                if (z10) {
                    Drawable O03 = O0(0, drawable);
                    if (O03 instanceof ShapeDrawable) {
                        if (((ShapeDrawable) O03).getPaint().getColor() == i10) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        try {
                            ((ShapeDrawable) O03).getPaint().setColor(i10);
                        } catch (Throwable unused) {
                            return z11;
                        }
                    } else {
                        O03.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                        z11 = false;
                    }
                    O02 = O0(1, drawable);
                } else {
                    O02 = O0(2, drawable);
                    z11 = false;
                }
                if (O02 instanceof ShapeDrawable) {
                    if (((ShapeDrawable) O02).getPaint().getColor() == i10 && !z11) {
                        z12 = false;
                    }
                    try {
                        ((ShapeDrawable) O02).getPaint().setColor(i10);
                        return z12;
                    } catch (Throwable unused2) {
                        return z12;
                    }
                }
                O02.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
                return z11;
            } catch (Throwable unused3) {
                return false;
            }
        }
        if (drawable instanceof RippleDrawable) {
            RippleDrawable rippleDrawable = (RippleDrawable) drawable;
            if (z10) {
                rippleDrawable.setColor(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}));
                return false;
            } else if (rippleDrawable.getNumberOfLayers() > 0) {
                Drawable drawable2 = rippleDrawable.getDrawable(0);
                if (drawable2 instanceof ShapeDrawable) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) drawable2;
                    if (shapeDrawable.getPaint().getColor() == i10) {
                        z12 = false;
                    }
                    shapeDrawable.getPaint().setColor(i10);
                    return z12;
                }
                drawable2.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY));
            }
        }
        return false;
    }

    public static void H(Context context, boolean z10) {
        float f10;
        float f11;
        TextPaint textPaint;
        float f12;
        Drawable[] drawableArr;
        M();
        if (!z10 && g3 == null) {
            Resources resources = context.getResources();
            b3 = resources.getDrawable(2131232836);
            f3 = resources.getDrawable(2131231760).mutate();
            g3 = new qg7(0, false, false, null);
            h3 = new qg7(0, false, true, null);
            i3 = new qg7(0, true, false, null);
            j3 = new qg7(0, true, true, null);
            k3 = new qg7(1, false, false, null);
            l3 = new qg7(1, false, true, null);
            m3 = new qg7(1, true, false, null);
            n3 = new qg7(1, true, true, null);
            lh8 lh8Var = new lh8();
            r3 = lh8Var;
            lh8Var.a("M 34.141 16.042 C 37.384 17.921 40.886 20.001 44.211 21.965 C 46.139 23.104 49.285 24.729 49.586 25.917 C 50.289 28.687 48.484 30 46.274 30 L 6 30.021 C 3.79 30.021 2.075 30.023 2 26.021 L 2.009 3.417 C 2.009 0.417 5.326 -0.58 7.068 0.417 C 10.545 2.406 25.024 10.761 34.141 16.042 Z", 166.0f);
            r3.a("M 37.843 17.769 C 41.143 19.508 44.131 21.164 47.429 23.117 C 48.542 23.775 49.623 24.561 49.761 25.993 C 50.074 28.708 48.557 30 46.347 30 L 6 30.012 C 3.79 30.012 2 28.222 2 26.012 L 2.009 4.609 C 2.009 1.626 5.276 0.664 7.074 1.541 C 10.608 3.309 28.488 12.842 37.843 17.769 Z", 200.0f);
            r3.a("M 40.644 18.756 C 43.986 20.389 49.867 23.108 49.884 25.534 C 49.897 27.154 49.88 24.441 49.894 26.059 C 49.911 28.733 48.6 30 46.39 30 L 6 30.013 C 3.79 30.013 2 28.223 2 26.013 L 2.008 5.52 C 2.008 2.55 5.237 1.614 7.079 2.401 C 10.656 4 31.106 14.097 40.644 18.756 Z", 217.0f);
            r3.a("M 43.782 19.218 C 47.117 20.675 50.075 21.538 50.041 24.796 C 50.022 26.606 50.038 24.309 50.039 26.104 C 50.038 28.736 48.663 30 46.453 30 L 6 29.986 C 3.79 29.986 2 28.196 2 25.986 L 2.008 6.491 C 2.008 3.535 5.196 2.627 7.085 3.316 C 10.708 4.731 33.992 14.944 43.782 19.218 Z", 234.0f);
            r3.a("M 47.421 16.941 C 50.544 18.191 50.783 19.91 50.769 22.706 C 50.761 24.484 50.76 23.953 50.79 26.073 C 50.814 27.835 49.334 30 47.124 30 L 5 30.01 C 2.79 30.01 1 28.22 1 26.01 L 1.001 10.823 C 1.001 8.218 3.532 6.895 5.572 7.26 C 7.493 8.01 47.421 16.941 47.421 16.941 Z", 267.0f);
            r3.a("M 47.641 17.125 C 50.641 18.207 51.09 19.935 51.078 22.653 C 51.07 24.191 51.062 21.23 51.088 23.063 C 51.109 24.886 49.587 27 47.377 27 L 5 27.009 C 2.79 27.009 1 25.219 1 23.009 L 0.983 11.459 C 0.983 8.908 3.414 7.522 5.476 7.838 C 7.138 8.486 47.641 17.125 47.641 17.125 Z", 300.0f);
            r3.a("M 48 7 C 50.21 7 52 8.79 52 11 C 52 19 52 19 52 19 C 52 21.21 50.21 23 48 23 L 4 23 C 1.79 23 0 21.21 0 19 L 0 11 C 0 8.79 1.79 7 4 7 C 48 7 48 7 48 7 Z", 383.0f);
            s3 = resources.getDrawable(2131232106).mutate();
            t3 = resources.getDrawable(2131232106).mutate();
            u3 = resources.getDrawable(2131232106).mutate();
            v3 = resources.getDrawable(2131232106).mutate();
            z3 = resources.getDrawable(2131232106).mutate();
            B3 = resources.getDrawable(2131232106).mutate();
            w3 = resources.getDrawable(2131232192).mutate();
            x3 = resources.getDrawable(2131232192).mutate();
            A3 = resources.getDrawable(2131232193).mutate();
            C3 = resources.getDrawable(2131232193).mutate();
            y3 = new pv7();
            F3 = resources.getDrawable(2131231319).mutate();
            G3 = resources.getDrawable(2131232439).mutate();
            H3 = resources.getDrawable(2131232439).mutate();
            I3 = resources.getDrawable(2131232439).mutate();
            J3 = resources.getDrawable(2131232439).mutate();
            K3 = resources.getDrawable(2131232347).mutate();
            L3 = resources.getDrawable(2131232347).mutate();
            M3 = resources.getDrawable(2131232347).mutate();
            N3 = resources.getDrawable(2131232347).mutate();
            O3 = resources.getDrawable(2131232311).mutate();
            P3 = resources.getDrawable(2131232311).mutate();
            Q3 = resources.getDrawable(2131232311).mutate();
            R3 = resources.getDrawable(2131232311).mutate();
            T3 = resources.getDrawable(2131232311).mutate();
            S3 = resources.getDrawable(2131232311).mutate();
            U3 = resources.getDrawable(2131232439).mutate();
            V3 = resources.getDrawable(2131232347).mutate();
            D3 = resources.getDrawable(2131232439).mutate();
            E3 = resources.getDrawable(2131232347).mutate();
            W3 = resources.getDrawable(2131232056).mutate();
            X3 = resources.getDrawable(2131232056).mutate();
            Y3 = resources.getDrawable(2131232056).mutate();
            Z3 = resources.getDrawable(2131232056).mutate();
            a4 = resources.getDrawable(2131232834);
            b4 = resources.getDrawable(2131232205).mutate();
            c4 = resources.getDrawable(2131232205).mutate();
            d4 = resources.getDrawable(2131232451);
            e4 = resources.getDrawable(2131231635).mutate();
            f4 = resources.getDrawable(2131231319);
            Drawable mutate = resources.getDrawable(2131230998).mutate();
            Drawable[] drawableArr2 = A4;
            drawableArr2[0] = mutate;
            Drawable mutate2 = resources.getDrawable(2131230998).mutate();
            Drawable[] drawableArr3 = B4;
            drawableArr3[0] = mutate2;
            Drawable mutate3 = resources.getDrawable(2131230998).mutate();
            Drawable[] drawableArr4 = C4;
            drawableArr4[0] = mutate3;
            Drawable mutate4 = resources.getDrawable(2131230998).mutate();
            Drawable[] drawableArr5 = D4;
            drawableArr5[0] = mutate4;
            drawableArr2[1] = resources.getDrawable(2131230997).mutate();
            drawableArr3[1] = resources.getDrawable(2131230997).mutate();
            drawableArr4[1] = resources.getDrawable(2131230997).mutate();
            drawableArr5[1] = resources.getDrawable(2131230997).mutate();
            I4 = resources.getDrawable(2131230996).mutate();
            J4 = resources.getDrawable(2131230995).mutate();
            K4 = resources.getDrawable(2131230995).mutate();
            int i10 = 0;
            while (true) {
                drawableArr = G4;
                if (i10 >= 2) {
                    break;
                }
                E4[i10] = resources.getDrawable(2131232593).mutate();
                F4[i10] = resources.getDrawable(2131232594).mutate();
                drawableArr[i10] = resources.getDrawable(2131232137).mutate();
                H4[i10] = resources.getDrawable(2131232332).mutate();
                i10++;
            }
            P4 = resources.getDrawable(2131231948).mutate();
            Q4 = resources.getDrawable(2131231948).mutate();
            R4 = resources.getDrawable(2131231946).mutate();
            S4 = resources.getDrawable(2131231946).mutate();
            g4 = resources.getDrawable(2131230897);
            h4 = resources.getDrawable(2131230902);
            i4 = resources.getDrawable(2131230901);
            p4 = resources.getDrawable(2131230900);
            r4 = resources.getDrawable(2131230899);
            q4 = resources.getDrawable(2131230896);
            s4 = resources.getDrawable(2131230903);
            t4 = resources.getDrawable(2131230898);
            u4 = resources.getDrawable(2131232544);
            v4 = resources.getDrawable(2131232268);
            w4 = resources.getDrawable(2131232269);
            x4 = resources.getDrawable(2131232074);
            y4 = resources.getDrawable(2131231235);
            z4 = resources.getDrawable(2131231236);
            j4 = resources.getDrawable(2131231246).mutate();
            L4 = resources.getDrawable(2131232482);
            k4 = resources.getDrawable(2131231094).mutate();
            l4 = resources.getDrawable(2131231093);
            m4 = resources.getDrawable(2131232449).mutate();
            n4 = resources.getDrawable(2131231762).mutate();
            o4 = resources.getDrawable(2131231139);
            int M10 = cn.M(2.0f);
            RectF rectF = new RectF();
            T4[0] = new Path();
            T4[0].moveTo(cn.M(7.0f), cn.M(3.0f));
            T4[0].lineTo(cn.M(14.0f), cn.M(3.0f));
            f10 = 14.0f;
            T4[0].lineTo(cn.M(21.0f), cn.M(10.0f));
            T4[0].lineTo(cn.M(21.0f), cn.M(20.0f));
            int i11 = M10 << 1;
            f11 = 3.0f;
            rectF.set(cn.M(21.0f) - i11, cn.M(19.0f) - M10, cn.M(21.0f), cn.M(19.0f) + M10);
            T4[0].arcTo(rectF, 0.0f, 90.0f, false);
            T4[0].lineTo(cn.M(6.0f), cn.M(21.0f));
            rectF.set(cn.M(5.0f), cn.M(19.0f) - M10, cn.M(5.0f) + i11, cn.M(19.0f) + M10);
            T4[0].arcTo(rectF, 90.0f, 90.0f, false);
            T4[0].lineTo(cn.M(5.0f), cn.M(4.0f));
            rectF.set(cn.M(5.0f), cn.M(3.0f), cn.M(5.0f) + i11, cn.M(3.0f) + i11);
            T4[0].arcTo(rectF, 180.0f, 90.0f, false);
            T4[0].close();
            T4[1] = new Path();
            T4[1].moveTo(cn.M(14.0f), cn.M(5.0f));
            T4[1].lineTo(cn.M(19.0f), cn.M(10.0f));
            T4[1].lineTo(cn.M(14.0f), cn.M(10.0f));
            T4[1].close();
            V4 = resources.getDrawable(2131231114).mutate();
            W4 = resources.getDrawable(2131232360).mutate();
            Drawable[][] drawableArr6 = O4;
            drawableArr6[0][0] = K(cn.M(44.0f), 2131232363);
            drawableArr6[0][1] = K(cn.M(44.0f), 2131232363);
            drawableArr6[1][0] = K(cn.M(44.0f), 2131232362);
            drawableArr6[1][1] = K(cn.M(44.0f), 2131232362);
            drawableArr6[2][0] = K(cn.M(44.0f), 2131232361);
            drawableArr6[2][1] = K(cn.M(44.0f), 2131232361);
            drawableArr6[3][0] = K(cn.M(44.0f), 2131232359);
            drawableArr6[3][1] = K(cn.M(44.0f), 2131232359);
            drawableArr6[4][0] = K(cn.M(44.0f), 2131232358);
            drawableArr6[4][1] = K(cn.M(44.0f), 2131232358);
            qr2 K10 = K(cn.M(44.0f), 2131232113);
            Drawable[] drawableArr7 = N4;
            drawableArr7[0] = K10;
            drawableArr7[1] = K(cn.M(44.0f), 2131232113);
            Drawable mutate5 = resources.getDrawable(2131232224).mutate();
            Drawable[] drawableArr8 = M4;
            drawableArr8[0] = mutate5;
            drawableArr8[1] = resources.getDrawable(2131232224).mutate();
            c3 = y50.e(context, 2131231036);
            d3 = y50.e(context, 2131232760);
            ?? drawable = new Drawable();
            Paint paint = new Paint(1);
            drawable.a = paint;
            paint.setShadowLayer(cn.M(4.0f), 0.0f, 0.0f, 1593835520);
            e3 = drawable;
            Vl.clear();
            Wl.clear();
            Drawable drawable2 = r4;
            int i12 = Vc;
            c("drawableBotInline", drawable2, i12);
            c("drawableBotWebView", s4, i12);
            c("drawableBotLock", u4, i12);
            c("drawableBotLink", p4, i12);
            c("drawable_botInvite", t4, i12);
            c("drawableGoIcon", o4, i12);
            c("drawableCommentSticker", w4, i12);
            c("drawableMsgError", d4, rd);
            c("drawableMsgIn", g3, -1);
            c("drawableMsgInSelected", h3, -1);
            c("drawableMsgInMedia", k3, -1);
            c("drawableMsgInMediaSelected", l3, -1);
            c("drawableMsgInInstant", b4, od);
            c("drawableMsgOut", i3, -1);
            c("drawableMsgOutSelected", j3, -1);
            c("drawableMsgOutMedia", m3, -1);
            c("drawableMsgOutMediaSelected", n3, -1);
            Drawable drawable3 = drawableArr4[0];
            int i13 = Gb;
            c("drawableMsgOutCallAudio", drawable3, i13);
            Drawable drawable4 = drawableArr5[0];
            int i14 = Hb;
            c("drawableMsgOutCallAudioSelected", drawable4, i14);
            c("drawableMsgOutCallVideo", drawableArr4[1], i13);
            c("drawableMsgOutCallVideo", drawableArr5[1], i14);
            c("drawableMsgOutCheck", s3, ub);
            c("drawableMsgOutCheckSelected", t3, vb);
            Drawable drawable5 = u3;
            int i15 = wb;
            c("drawableMsgOutCheckRead", drawable5, i15);
            Drawable drawable6 = v3;
            int i16 = xb;
            c("drawableMsgOutCheckReadSelected", drawable6, i16);
            c("drawableMsgOutHalfCheck", w3, i15);
            c("drawableMsgOutHalfCheckSelected", x3, i16);
            c("drawableMsgOutInstant", c4, i13);
            c("drawableMsgOutMenu", Y3, Eb);
            c("drawableMsgOutMenuSelected", Z3, Fb);
            Drawable drawable7 = Q3;
            int i17 = Cb;
            c("drawableMsgOutPinned", drawable7, i17);
            Drawable drawable8 = R3;
            int i18 = Db;
            c("drawableMsgOutPinnedSelected", drawable8, i18);
            c("drawableMsgOutReplies", M3, i17);
            c("drawableMsgOutReplies", N3, i18);
            c("drawableMsgOutViews", I3, i17);
            c("drawableMsgOutViewsSelected", J3, i18);
            Drawable drawable9 = B3;
            int i19 = Tc;
            c("drawableMsgStickerCheck", drawable9, i19);
            c("drawableMsgStickerHalfCheck", C3, i19);
            c("drawableMsgStickerPinned", S3, i19);
            c("drawableMsgStickerReplies", E3, i19);
            c("drawableMsgStickerViews", D3, i19);
            c("drawableReplyIcon", l4, i12);
            c("drawableCloseIcon", m4, i12);
            c("drawableMoreIcon", n4, i12);
            c("drawableShareIcon", k4, i12);
            c("drawableMuteIcon", e4, Zc);
            c("drawableLockIcon", f4, ad);
            c("drawable_chat_pollHintDrawableOut", drawableArr[1], Ib);
            c("drawable_chat_pollHintDrawableIn", drawableArr[0], vd);
            j(z10, false);
        } else {
            f10 = 14.0f;
            f11 = 3.0f;
        }
        if (!z10 && (textPaint = w2) != null) {
            textPaint.setTextSize(cn.M(12.0f));
            x2.setTextSize(cn.M(12.0f));
            y2.setTextSize(cn.M(11.0f));
            A2.setTextSize(cn.M(15.0f));
            B2.setTextSize(cn.M(15.0f));
            C2.setTextSize(cn.M(13.0f));
            H2.setTextSize(cn.M(12.0f));
            z2.setTextSize(cn.M(12.0f));
            I2.setTextSize(cn.M(16.0f));
            J2.setTextSize(cn.M(15.0f));
            K2.setTextSize(cn.M(15.0f));
            L2.setTextSize(cn.M(15.0f));
            M2.setTextSize(cn.M(13.0f));
            D2.setTextSize(cn.M(12.0f));
            Q2.setTextSize(cn.M(f12));
            S2.setTextSize(cn.M(f12));
            T2.setTextSize(cn.M(f12));
            float f13 = (((xwa.S0 << 1) + 10) / f11) - 1.0f;
            X2.setTextSize(cn.M(f13));
            R2.setTextSize(cn.M(f12));
            O2.setTextSize(cn.M(f13));
            P2.setTextSize(cn.M(12.0f));
            N2.setTextSize(cn.M(12.0f));
            E2.setTextSize(cn.M(13.0f));
            F2.setTextSize(cn.M(13.0f));
            G2.setTextSize(cn.M(13.0f));
            V1.setStrokeWidth(cn.M(1.0f));
            X1.setStrokeWidth(cn.M(1.1f));
            m2.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
            n2.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
            o2.setTextSize(cn.M(Math.max(16, xwa.S0) - 3));
            p2.setTextSize(cn.M(Math.max(16, xwa.S0)));
            Z2.setTextSize(cn.M(15.0f));
            a3.setTextSize(cn.M(13.0f));
            e2.setStrokeWidth(cn.M(f11));
            f2.setStrokeWidth(cn.M(2.33f));
            Y2.setTextSize(cn.M(f10));
            Y2.setTypeface(cn.o());
        }
    }

    public static k3a H0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{(i11 & 16777215) | 419430400}), null, Z(i10, -1));
    }

    public static void H1(View view, View view2, oqa oqaVar) {
        if (view != null && view2 != null) {
            int[] iArr = rm;
            view.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            view2.getLocationOnScreen(iArr);
            if (view2 instanceof o9c) {
                Bitmap bitmap = M0(oqaVar.b).a[0].g;
                if (bitmap != null && M0(oqaVar.b).a[0].h == null) {
                    float width = bitmap.getWidth();
                    i10 = (int) ((((view2.getMeasuredWidth() - (Math.max(view2.getMeasuredWidth() / width, view2.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) - ((o9c) view2).M) + i10);
                } else {
                    i10 = (int) (i10 + (-((o9c) view2).M));
                }
                i11 = (int) (i11 + (-((o9c) view2).N));
            }
            float measuredHeight = view2.getMeasuredHeight();
            if (view2 instanceof j5b) {
                j5b j5bVar = (j5b) view2;
                i11 -= j5bVar.getBackgroundTranslationY();
                measuredHeight = j5bVar.getBackgroundSizeY();
            }
            oqaVar.c(view2.getMeasuredWidth(), measuredHeight, i10 - iArr[0], i11 - iArr[1]);
        }
    }

    public static ShapeDrawable I(int i10, int i11) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static String I0() {
        y6c y6cVar = I.m0;
        if (y6cVar != null) {
            return y6cVar.c;
        }
        if (f1()) {
            return "t";
        }
        return "d";
    }

    public static void I1(c7c c7cVar, b7c b7cVar, TLRPC.TL_theme tL_theme, int i10, boolean z10) {
        TLRPC.ThemeSettings themeSettings;
        String str;
        boolean z11;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z12;
        if (tL_theme != null) {
            if (tL_theme.settings.size() > 0) {
                themeSettings = tL_theme.settings.get(0);
            } else {
                themeSettings = null;
            }
            HashMap hashMap = H;
            if (themeSettings != null) {
                if (c7cVar == null) {
                    String p02 = p0(themeSettings);
                    if (p02 != null && (c7cVar = (c7c) hashMap.get(p02)) != null) {
                        b7cVar = (b7c) c7cVar.g0.get(tL_theme.id);
                    } else {
                        return;
                    }
                }
                if (b7cVar != null) {
                    TLRPC.TL_theme tL_theme2 = b7cVar.r;
                    if (tL_theme2 != null) {
                        c7cVar.g0.remove(tL_theme2.id);
                    }
                    b7cVar.r = tL_theme;
                    b7cVar.t = i10;
                    c7cVar.g0.put(tL_theme.id, b7cVar);
                    if (!c7c.a(b7cVar, themeSettings)) {
                        c7c.g(b7cVar, themeSettings);
                        c7c c7cVar2 = I;
                        if (c7cVar2 == c7cVar && c7cVar2.c0 == b7cVar.a) {
                            s1(false, false);
                            c7c c7cVar3 = I;
                            if (J == c7cVar3) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            K1(c7cVar3, z12, -1, null);
                        }
                    }
                    TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                    if (wallPaper != null && (wallPaperSettings = wallPaper.settings) != null && wallPaperSettings.motion) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    b7cVar.q = z11;
                    c7cVar.X = false;
                } else {
                    return;
                }
            } else {
                if (c7cVar != null) {
                    str = c7cVar.k();
                    hashMap.remove(str);
                } else {
                    str = "remote" + tL_theme.id;
                    c7cVar = (c7c) hashMap.get(str);
                }
                if (c7cVar == null) {
                    return;
                }
                c7cVar.J = tL_theme;
                c7cVar.a = tL_theme.title;
                File file = new File(c7cVar.b);
                File file2 = new File(a.h(), pl4.q(str, ".attheme"));
                if (!file.equals(file2)) {
                    try {
                        cn.E(file, file2);
                        c7cVar.b = file2.getAbsolutePath();
                    } catch (Exception e10) {
                        rk4.g(e10, true);
                    }
                }
                if (z10) {
                    c7cVar.K = false;
                    c7cVar.k0 = null;
                    c7cVar.l0 = null;
                    v28.f(c7cVar.I).a(c7cVar, v28.a2);
                    v28.f(c7cVar.I).a(c7cVar, v28.b2);
                    mk4 I10 = mk4.I(c7cVar.I);
                    TLRPC.TL_theme tL_theme3 = c7cVar.J;
                    I10.a0(tL_theme3.document, tL_theme3, 1, 1);
                } else {
                    c7cVar.X = false;
                }
                hashMap.put(c7cVar.k(), c7cVar);
            }
            x1(true, false);
        }
    }

    public static ShapeDrawable J(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(i10);
        shapeDrawable.setIntrinsicHeight(i10);
        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f10, i11, i12, Shader.TileMode.CLAMP));
        return shapeDrawable;
    }

    public static k3a J0(int i10, int i11, z6c z6cVar) {
        if (i11 >= 0) {
            return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), new ColorDrawable(u0(i11, z6cVar)), new ColorDrawable(-1));
        }
        return d0(i10, 2, -1);
    }

    public static void J1(c7c c7cVar) {
        Collections.sort(c7cVar.f0, new zea((byte) 15));
    }

    public static qr2 K(int i10, int i11) {
        Drawable drawable;
        if (i11 != 0) {
            drawable = y50.e(a.b, i11);
        } else {
            drawable = null;
        }
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(-1);
        qr2 qr2Var = new qr2(shapeDrawable, drawable);
        qr2Var.h = i10;
        qr2Var.n = i10;
        return qr2Var;
    }

    public static k3a K0(z6c z6cVar, boolean z10) {
        int u02 = u0(c6, z6cVar);
        if (z10) {
            return J0(u02, X5, z6cVar);
        }
        return d0(u02, 2, -1);
    }

    public static void K1(c7c c7cVar, boolean z10, int i10, View view) {
        int[] iArr = new int[2];
        if (view != null && view.isAttachedToWindow()) {
            view.getLocationInWindow(iArr);
            iArr[0] = (view.getMeasuredWidth() / 2) + iArr[0];
            iArr[1] = (view.getMeasuredHeight() / 2) + iArr[1];
        } else {
            iArr[0] = cn.q.x / 2;
            iArr[1] = 0;
        }
        v28.e().k(v28.C4, c7cVar, Boolean.valueOf(z10), iArr, Integer.valueOf(i10), Boolean.TRUE, null);
    }

    public static k3a L(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new p6c(i11, i12));
    }

    public static k3a L0(boolean z10) {
        int v02 = v0(null, c6, false);
        if (z10) {
            return J0(v02, X5, null);
        }
        return d0(v02, 2, -1);
    }

    public static int L1(SparseIntArray sparseIntArray) {
        int i10 = pb;
        int i11 = qb;
        int i12 = lb;
        int[] iArr = {i12, ob, i10, i11};
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < 4; i17++) {
            int i18 = iArr[i17];
            if (i18 == i12 || sparseIntArray.indexOfKey(i18) >= 0) {
                int i19 = sparseIntArray.get(i18, Zl[i18]);
                int red = Color.red(i19) + i13;
                int green = Color.green(i19) + i15;
                i14++;
                i16 = Color.blue(i19) + i16;
                i15 = green;
                i13 = red;
            }
        }
        return Color.rgb(i13 / i14, i15 / i14, i16 / i14);
    }

    public static void M() {
        N();
        if (w2 == null) {
            w2 = new TextPaint(1);
            TextPaint textPaint = new TextPaint(1);
            x2 = textPaint;
            TextPaint h10 = bxb.h(textPaint, 1);
            y2 = h10;
            TextPaint h11 = bxb.h(h10, 1);
            A2 = h11;
            h11.setTypeface(cn.o());
            Q1 = new Paint(1);
            Paint paint = new Paint(1);
            R1 = paint;
            Paint.Style style = Paint.Style.STROKE;
            paint.setStyle(style);
            Paint paint2 = R1;
            Paint.Cap cap = Paint.Cap.ROUND;
            paint2.setStrokeCap(cap);
            TextPaint textPaint2 = new TextPaint(1);
            B2 = textPaint2;
            C2 = bxb.h(textPaint2, 1);
            Paint paint3 = new Paint();
            S1 = paint3;
            paint3.setPathEffect(jj6.c());
            Paint paint4 = new Paint();
            T1 = paint4;
            paint4.setPathEffect(jj6.c());
            Paint paint5 = new Paint();
            U1 = paint5;
            paint5.setPathEffect(jj6.c());
            Paint paint6 = new Paint(1);
            e2 = paint6;
            paint6.setStrokeCap(cap);
            e2.setStyle(style);
            e2.setColor(-1610612737);
            Paint paint7 = new Paint(1);
            f2 = paint7;
            paint7.setStrokeCap(cap);
            f2.setStyle(style);
            H2 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            z2 = textPaint3;
            textPaint3.setTypeface(Typeface.DEFAULT_BOLD);
            TextPaint textPaint4 = new TextPaint(1);
            I2 = textPaint4;
            J2 = bxb.h(textPaint4, 1);
            TextPaint textPaint5 = new TextPaint(1);
            K2 = textPaint5;
            TextPaint h12 = bxb.h(textPaint5, 1);
            L2 = h12;
            M2 = bxb.h(h12, 1);
            D2 = new TextPaint(1);
            TextPaint textPaint6 = new TextPaint(1);
            E2 = textPaint6;
            F2 = bxb.h(textPaint6, 1);
            N2 = new TextPaint(1);
            O2 = new TextPaint(1);
            P2 = new TextPaint(1);
            TextPaint textPaint7 = new TextPaint(1);
            Q2 = textPaint7;
            R2 = bxb.h(textPaint7, 1);
            TextPaint textPaint8 = new TextPaint(1);
            S2 = textPaint8;
            T2 = bxb.h(textPaint8, 1);
            TextPaint textPaint9 = new TextPaint(1);
            X2 = textPaint9;
            W2 = bxb.h(textPaint9, 1);
            Y2 = new TextPaint(1);
            TextPaint textPaint10 = new TextPaint(1);
            G2 = textPaint10;
            textPaint10.setTypeface(cn.o());
            Paint paint8 = new Paint(1);
            V1 = paint8;
            paint8.setStyle(style);
            V1.setStrokeCap(cap);
            W1 = new Paint(1);
            Paint paint9 = new Paint(1);
            X1 = paint9;
            paint9.setStyle(style);
            X1.setStrokeCap(cap);
            Y1 = new Paint(1);
            Z1 = new Paint(1);
            a2 = new Paint(1);
            Paint paint10 = new Paint(1);
            b2 = paint10;
            paint10.setStyle(style);
            b2.setStrokeCap(cap);
            m2 = new TextPaint(1);
            n2 = new TextPaint(1);
            o2 = new TextPaint(1);
            TextPaint h13 = bxb.h(m2, 1);
            p2 = h13;
            h13.setTypeface(cn.o());
            c2 = new Paint(1);
            TextPaint textPaint11 = new TextPaint(1);
            Z2 = textPaint11;
            a3 = bxb.h(textPaint11, 1);
            d2 = new Paint();
            new Paint(1);
            g2 = new Paint(1);
            h2 = new Paint(1);
            TextPaint textPaint12 = m2;
            int i10 = Tc;
            d(i10, textPaint12, "paintChatActionText");
            d(i10, n2, "paintChatActionText2");
            d(i10, o2, "paintChatActionText3");
            d(yd, K2, "paintChatBotButton");
            d(De, d2, "paintChatComposeBackground");
            d(hd, c2, "paintChatTimeBackground");
        }
    }

    public static mqa M0(z6c z6cVar) {
        if (z6cVar != null) {
            return z6cVar.d();
        }
        return X;
    }

    public static void M1(e eVar) {
        String M02;
        if (o != 0) {
            if (eVar != null) {
                try {
                    b61 b02 = b61.b0(eVar);
                    if (o == 3) {
                        M02 = uo6.M0(2131753739, "AutoNightSystemModeOff");
                    } else {
                        M02 = uo6.M0(2131753744, "AutoNightModeOff");
                    }
                    b02.J(2131623938, M02, uo6.M0(2131745051, "Settings"), 5000, false, new p89(eVar, (byte) 8)).j();
                } catch (Exception e10) {
                    rk4.g(e10, true);
                }
            }
            o = 0;
            v1();
            x();
        }
    }

    public static void N() {
        synchronized (c) {
            if (i2 == null) {
                i2 = new TextPaint(1);
                r2 = new TextPaint(1);
                s2 = new TextPaint[6];
                t2 = new TextPaint(1);
                u2 = new TextPaint(1);
                v2 = new TextPaint(1);
                TextPaint textPaint = new TextPaint(1);
                q2 = textPaint;
                textPaint.setTypeface(cn.o());
                TextPaint textPaint2 = new TextPaint(1);
                Q2 = textPaint2;
                textPaint2.setTypeface(cn.o());
                TextPaint textPaint3 = new TextPaint(1);
                S2 = textPaint3;
                textPaint3.setTypeface(cn.o());
                T2 = new TextPaint(1);
                U2 = new TextPaint(1);
                V2 = new TextPaint(1);
                W2 = new TextPaint(1);
                TextPaint textPaint4 = new TextPaint(1);
                X2 = textPaint4;
                textPaint4.setTypeface(cn.o());
                R2 = new TextPaint(1);
                O2 = new TextPaint(1);
                N2 = new TextPaint(1);
                TextPaint textPaint5 = new TextPaint(1);
                j2 = textPaint5;
                Typeface typeface = Typeface.MONOSPACE;
                textPaint5.setTypeface(typeface);
                TextPaint textPaint6 = new TextPaint(1);
                k2 = textPaint6;
                textPaint6.setTypeface(typeface);
                TextPaint textPaint7 = new TextPaint(1);
                l2 = textPaint7;
                textPaint7.setTypeface(typeface);
                new TextPaint(1);
                P2 = new TextPaint(1);
            }
            float[] fArr = {0.68f, 0.46f, 0.34f, 0.28f, 0.22f, 0.19f};
            int i10 = 0;
            while (true) {
                TextPaint[] textPaintArr = s2;
                if (i10 < textPaintArr.length) {
                    textPaintArr[i10] = new TextPaint(1);
                    s2[i10].setTextSize(cn.M(fArr[i10] * 120.0f));
                    i10++;
                } else {
                    t2.setTextSize(cn.M(46.0f));
                    u2.setTextSize(cn.M(38.0f));
                    v2.setTextSize(cn.M(30.0f));
                    i2.setTextSize(cn.M(xwa.S0));
                    r2.setTextSize(cn.M(14.0f));
                    q2.setTextSize(cn.M(15.0f));
                    float f10 = ((xwa.S0 << 1) + 10) / 3.0f;
                    Q2.setTextSize(cn.M(f10));
                    S2.setTextSize(cn.M(f10));
                    T2.setTextSize(cn.M(f10));
                    float f11 = f10 - 1.0f;
                    U2.setTextSize(cn.M(f11));
                    V2.setTextSize(cn.M(f10));
                    P2.setTextSize(cn.M(12.0f));
                    X2.setTextSize(cn.M(f11));
                    W2.setTextSize(cn.M(f10 - 2.0f));
                    R2.setTextSize(cn.M(f10));
                    O2.setTextSize(cn.M(f11));
                    j2.setTextSize(cn.M(Math.max(Math.min(10, xwa.S0 - 1), xwa.S0 - 2)));
                    k2.setTextSize(cn.M(Math.max(Math.min(10, xwa.S0 - 2), xwa.S0 - 3)));
                    l2.setTextSize(cn.M(Math.max(Math.min(10, xwa.S0 - 2), xwa.S0 - 5)));
                }
            }
        }
    }

    public static int N0(String str) {
        if (str == null) {
            return 0;
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -2115747302:
                if (str.equals("paintChatMessageBackgroundSelected")) {
                    c10 = 0;
                    break;
                }
                break;
            case 561929466:
                if (str.equals("paintChatActionBackground")) {
                    c10 = 1;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 3;
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }

    public static void N1(qh7 qh7Var) {
        i70 i70Var = X4;
        if (i70Var == null) {
            return;
        }
        if (i70Var.i != null && qh7Var != null) {
            HashMap hashMap = Y4;
            if (hashMap == null) {
                hashMap = new HashMap();
                Y4 = hashMap;
            }
            hashMap.put(qh7Var, X4);
            X4.d(false, null);
            cn.h3(new wv1(qh7Var, (byte) 3), 200L);
            X4 = null;
            return;
        }
        i70Var.i = null;
    }

    public static void O(Context context) {
        if (h0 == null) {
            Paint paint = new Paint();
            h0 = paint;
            paint.setStrokeWidth(1.0f);
            Paint paint2 = new Paint();
            i0 = paint2;
            paint2.setStrokeWidth(1.0f);
            n0 = new Paint(1);
            Paint paint3 = new Paint(1);
            l0 = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            l0.setStrokeWidth(cn.M(2.0f));
            l0.setStrokeCap(Paint.Cap.ROUND);
            Paint paint4 = new Paint(1);
            k0 = paint4;
            paint4.setColor(0);
            k0.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            m0 = new Paint(1);
            Paint paint5 = new Paint();
            j0 = paint5;
            paint5.setPathEffect(jj6.c());
            Resources resources = context.getResources();
            Drawable drawable = resources.getDrawable(2131231006);
            Drawable[] drawableArr = o0;
            drawableArr[0] = drawable;
            drawableArr[1] = resources.getDrawable(2131231223);
            drawableArr[2] = resources.getDrawable(2131232177);
            drawableArr[3] = resources.getDrawable(2131232179);
            drawableArr[4] = resources.getDrawable(2131232175);
            drawableArr[5] = resources.getDrawable(2131232174);
            drawableArr[6] = resources.getDrawable(2131232173);
            drawableArr[7] = resources.getDrawable(2131232176);
            drawableArr[8] = resources.getDrawable(2131232178);
            drawableArr[9] = resources.getDrawable(2131232172);
            drawableArr[10] = resources.getDrawable(2131232177);
            drawableArr[11] = resources.getDrawable(2131231005);
            drawableArr[12] = resources.getDrawable(2131232503);
            drawableArr[13] = resources.getDrawable(2131232401);
            drawableArr[14] = resources.getDrawable(2131231122);
            drawableArr[15] = resources.getDrawable(2131231187);
            drawableArr[16] = resources.getDrawable(2131231185);
            drawableArr[17] = resources.getDrawable(2131231625);
            drawableArr[18] = resources.getDrawable(2131231618);
            drawableArr[19] = resources.getDrawable(2131231623);
            drawableArr[20] = resources.getDrawable(2131231116);
            drawableArr[21] = resources.getDrawable(2131231115);
            drawableArr[22] = resources.getDrawable(2131231129);
            drawableArr[23] = resources.getDrawable(2131231130);
            drawableArr[24] = resources.getDrawable(2131231182);
            vi9 vi9Var = s1;
            if (vi9Var != null) {
                vi9Var.setCallback(null);
                s1.y(false);
            }
            vi9 vi9Var2 = t1;
            if (vi9Var2 != null) {
                vi9Var2.y(false);
            }
            vi9 vi9Var3 = u1;
            if (vi9Var3 != null) {
                vi9Var3.y(false);
            }
            vi9 vi9Var4 = v1;
            if (vi9Var4 != null) {
                vi9Var4.y(false);
            }
            vi9 vi9Var5 = w1;
            if (vi9Var5 != null) {
                vi9Var5.y(false);
            }
            vi9 vi9Var6 = x1;
            if (vi9Var6 != null) {
                vi9Var6.y(false);
            }
            s1 = new vi9(2131623979, cn.M(36.0f), cn.M(36.0f), false, null);
            t1 = new vi9(2131623978, cn.M(36.0f), cn.M(36.0f), false, null);
            u1 = new vi9(2131623984, cn.M(36.0f), cn.M(36.0f), false, null);
            v1 = new vi9(2131623981, cn.M(36.0f), cn.M(36.0f), false, null);
            w1 = new vi9(2131623985, cn.M(36.0f), cn.M(36.0f), false, null);
            x1 = new vi9(2131623974, cn.M(30.0f), cn.M(30.0f), false, null);
            F1 = new vi9(2131624257, cn.M(36.0f), cn.M(36.0f), false, null);
            G1 = new vi9(2131624260, cn.M(36.0f), cn.M(36.0f), false, null);
            J1 = new vi9(2131624259, cn.M(36.0f), cn.M(36.0f), false, null);
            K1 = new vi9(2131624262, cn.M(36.0f), cn.M(36.0f), false, null);
            H1 = new vi9(2131624255, cn.M(36.0f), cn.M(36.0f), false, null);
            M1 = new vi9(2131624261, cn.M(36.0f), cn.M(36.0f), false, null);
            L1 = new vi9(2131624258, cn.M(36.0f), cn.M(36.0f), false, null);
            I1 = new vi9(2131624254, cn.M(28.0f), cn.M(28.0f), false, null);
            k();
        }
    }

    public static Drawable O0(int i10, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 29 && (drawable instanceof StateListDrawable)) {
            return ((StateListDrawable) drawable).getStateDrawable(i10);
        }
        if (nm == null) {
            try {
                nm = StateListDrawable.class.getDeclaredMethod("getStateDrawable", Integer.TYPE);
            } catch (Throwable unused) {
            }
        }
        Method method = nm;
        if (method != null) {
            try {
                return (Drawable) method.invoke(drawable, Integer.valueOf(i10));
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }

    public static boolean O1(int i10, int i11) {
        float red = Color.red(i10) / 255.0f;
        float green = Color.green(i10) / 255.0f;
        float blue = Color.blue(i10) / 255.0f;
        float red2 = ((Color.red(i11) / 255.0f) * 0.5f) + (red * 0.5f);
        float green2 = (((Color.green(i11) / 255.0f) * 0.5f) + (green * 0.5f)) * 0.7152f;
        float blue2 = (((Color.blue(i11) / 255.0f) * 0.5f) + (blue * 0.5f)) * 0.0722f;
        float f10 = blue * 0.0722f;
        float f11 = f10 + (green * 0.7152f) + (red * 0.2126f);
        if (blue2 + green2 + (red2 * 0.2126f) <= 0.705f && f11 <= 0.705f) {
            return false;
        }
        return true;
    }

    public static pu7 P(int i10, int i11) {
        int i12;
        int i13;
        pu7 pu7Var = new pu7(false, -2368069, -9722489, -2762611, -7817084);
        Bitmap bitmap = null;
        if (i10 > 0 && i11 > 0) {
            i13 = i10;
            i12 = i11;
        } else {
            Point point = cn.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            ohd c10 = did.c();
            if (c10 != null) {
                bitmap = c10.a;
            }
            i12 = max;
            i13 = min;
        }
        if (bitmap == null) {
            bitmap = kzb.c(1.0f, 2131623998, i13, i12, -16777216, 2);
        }
        pu7Var.v(34, bitmap);
        pu7Var.w(pu7Var.f());
        return pu7Var;
    }

    public static float[] P0(int i10) {
        ThreadLocal threadLocal;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        threadLocal = km;
                    } else {
                        threadLocal = jm;
                    }
                } else {
                    threadLocal = im;
                }
            } else {
                threadLocal = hm;
            }
        } else {
            threadLocal = gm;
        }
        float[] fArr = (float[]) threadLocal.get();
        if (fArr == null) {
            float[] fArr2 = new float[3];
            threadLocal.set(fArr2);
            return fArr2;
        }
        return fArr;
    }

    public static void Q(Context context) {
        O(context);
        if (I0 == null) {
            TextPaint textPaint = new TextPaint(1);
            I0 = textPaint;
            TextPaint h10 = bxb.h(textPaint, 1);
            J0 = h10;
            h10.setTypeface(cn.o());
            t0 = new Paint(1);
            q0 = new Paint(1);
            x0 = new Paint(1);
        }
        I0.setTextSize(cn.M(12.0f));
        J0.setTextSize(cn.M(13.0f));
        if (y0 == null) {
            Resources resources = context.getResources();
            y0 = new TextPaint[2];
            z0 = new TextPaint[2];
            C0 = new TextPaint[2];
            E0 = new TextPaint[2];
            for (int i10 = 0; i10 < 2; i10++) {
                y0[i10] = new TextPaint(1);
                y0[i10].setTypeface(cn.o());
                z0[i10] = new TextPaint(1);
                z0[i10].setTypeface(cn.o());
                C0[i10] = new TextPaint(1);
                E0[i10] = new TextPaint(1);
            }
            TextPaint textPaint2 = new TextPaint(1);
            A0 = textPaint2;
            TextPaint h11 = bxb.h(textPaint2, 1);
            B0 = h11;
            TextPaint h12 = bxb.h(h11, 1);
            D0 = h12;
            F0 = bxb.h(h12, 1);
            G0 = new TextPaint(1);
            H0 = new TextPaint(1);
            TextPaint textPaint3 = new TextPaint(1);
            K0 = textPaint3;
            TextPaint h13 = bxb.h(textPaint3, 1);
            L0 = h13;
            M0 = bxb.h(h13, 1);
            N0 = new TextPaint(1);
            TextPaint textPaint4 = new TextPaint(1);
            O0 = textPaint4;
            textPaint4.setTypeface(cn.o());
            r0 = new Paint();
            s0 = new Paint(1);
            v0 = new Paint(1);
            u0 = new Paint(1);
            w0 = new Paint(1);
            X0 = resources.getDrawable(2131231638);
            Y0 = resources.getDrawable(2131232257);
            Q0 = resources.getDrawable(2131231632).mutate();
            P0 = resources.getDrawable(2131231034).mutate();
            R0 = resources.getDrawable(2131231998).mutate();
            S0 = resources.getDrawable(2131231632).mutate();
            T0 = resources.getDrawable(2131231634);
            U0 = new pv7();
            V0 = resources.getDrawable(2131231641);
            W0 = resources.getDrawable(2131231637).mutate();
            Z0 = resources.getDrawable(2131231635).mutate();
            a1 = resources.getDrawable(2131231640).mutate();
            b1 = resources.getDrawable(2131231956).mutate();
            c1 = resources.getDrawable(2131232831).mutate();
            d1 = new cba(0);
            e1 = new cba(1);
            f1 = new cba(2);
            g1 = resources.getDrawable(2131232832).mutate();
            k1 = resources.getDrawable(2131231104).mutate();
            l1 = resources.getDrawable(2131231106).mutate();
            m1 = resources.getDrawable(2131231105).mutate();
            n1 = resources.getDrawable(2131231104).mutate();
            o1 = resources.getDrawable(2131231106).mutate();
            p1 = resources.getDrawable(2131231105).mutate();
            h1 = resources.getDrawable(2131231636);
            i1 = resources.getDrawable(2131232311).mutate();
            j1 = resources.getDrawable(2131232311).mutate();
            r1 = resources.getDrawable(2131232256);
            p0 = resources.getDrawable(2131232605);
            RectF rectF = new RectF();
            U4[0] = new Path();
            U4[2] = new Path();
            float M10 = cn.M(12.0f);
            float M11 = cn.M(12.0f);
            rectF.set(M10 - cn.M(5.0f), M11 - cn.M(5.0f), cn.M(5.0f) + M10, cn.M(5.0f) + M11);
            U4[2].arcTo(rectF, -160.0f, -110.0f, true);
            U4[2].arcTo(rectF, 20.0f, -110.0f, true);
            U4[0].moveTo(M10, cn.M(8.0f) + M11);
            U4[0].lineTo(M10, cn.M(2.0f) + M11);
            U4[0].lineTo(cn.M(3.0f) + M10, cn.M(5.0f) + M11);
            U4[0].close();
            U4[0].moveTo(M10, M11 - cn.M(8.0f));
            U4[0].lineTo(M10, M11 - cn.M(2.0f));
            U4[0].lineTo(M10 - cn.M(3.0f), M11 - cn.M(5.0f));
            U4[0].close();
            n();
        }
        D0.setTextSize(cn.M(14.0f));
        F0.setTextSize(cn.M(12.0f));
        G0.setTextSize(cn.M(12.0f));
        G0.setTypeface(cn.o());
        H0.setTextSize(cn.M(12.0f));
        H0.setTypeface(cn.o());
        K0.setTextSize(cn.M(13.0f));
        L0.setTextSize(cn.M(11.0f));
        M0.setTextSize(cn.M(15.0f));
        N0.setTextSize(cn.M(15.0f));
        O0.setTextSize(cn.M(10.0f));
        A0.setTextSize(cn.M(16.0f));
        B0.setTextSize(cn.M(16.0f));
    }

    public static c7c Q0(String str) {
        return (c7c) H.get(str);
    }

    public static s6c R(Context context) {
        return S(context, v0(null, o5, false), v0(null, p5, false));
    }

    public static Drawable R0(String str) {
        return (Drawable) Vl.get(str);
    }

    public static s6c S(Context context, int i10, int i11) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(2131232714).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(i10, mode));
        Drawable mutate2 = resources.getDrawable(2131232715).mutate();
        mutate2.setColorFilter(new PorterDuffColorFilter(i11, mode));
        ?? stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, 16842908}, mutate2);
        stateListDrawable.addState(new int[]{16842908}, mutate2);
        stateListDrawable.addState(StateSet.WILD_CARD, mutate);
        return stateListDrawable;
    }

    public static Drawable S0(String str, z6c z6cVar) {
        Drawable drawable;
        if (z6cVar != null) {
            drawable = z6cVar.getDrawable(str);
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return (Drawable) Vl.get(str);
    }

    public static s6c T(Context context, int i10, int i11, int i12) {
        Resources resources = context.getResources();
        Drawable mutate = resources.getDrawable(i10).mutate();
        if (i11 != 0) {
            mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        }
        Drawable mutate2 = resources.getDrawable(i10).mutate();
        if (i12 != 0) {
            mutate2.setColorFilter(new PorterDuffColorFilter(i12, PorterDuff.Mode.MULTIPLY));
        }
        ?? stateListDrawable = new StateListDrawable();
        stateListDrawable.setEnterFadeDuration(1);
        stateListDrawable.setExitFadeDuration(200);
        stateListDrawable.addState(new int[]{16842913}, mutate2);
        stateListDrawable.addState(new int[0], mutate);
        return stateListDrawable;
    }

    public static SparseIntArray T0(File file, String str, String[] strArr) {
        boolean z10;
        File file2;
        FileInputStream fileInputStream;
        int intValue;
        SparseIntArray sparseIntArray = new SparseIntArray();
        FileInputStream fileInputStream2 = null;
        try {
            byte[] bArr = new byte[1024];
            if (str != null) {
                file2 = o0(str);
            } else {
                file2 = file;
            }
            fileInputStream = new FileInputStream(file2);
            int i10 = -1;
            int i11 = -1;
            int i12 = 0;
            boolean z11 = false;
            while (true) {
                try {
                    int read = fileInputStream.read(bArr);
                    if (read == i10) {
                        break;
                    }
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = i12;
                    while (true) {
                        if (i13 >= read) {
                            break;
                        }
                        if (bArr[i13] == 10) {
                            int i16 = i13 - i14;
                            int i17 = i16 + 1;
                            String str2 = new String(bArr, i14, i16);
                            if (str2.startsWith("WLS=")) {
                                if (strArr != null && strArr.length > 0) {
                                    strArr[0] = str2.substring(4);
                                }
                            } else if (str2.startsWith("WPS")) {
                                i11 = i15 + i17;
                                z11 = true;
                                break;
                            } else {
                                int indexOf = str2.indexOf(61);
                                if (indexOf != i10) {
                                    String substring = str2.substring(0, indexOf);
                                    String substring2 = str2.substring(indexOf + 1);
                                    if (substring2.length() > 0 && substring2.charAt(0) == '#') {
                                        try {
                                            intValue = Color.parseColor(substring2);
                                        } catch (Exception unused) {
                                            intValue = Utilities.z(substring2).intValue();
                                        }
                                    } else {
                                        intValue = Utilities.z(substring2).intValue();
                                    }
                                    int d10 = nof.d(substring);
                                    if (d10 >= 0) {
                                        sparseIntArray.put(d10, intValue);
                                    }
                                }
                            }
                            i14 += i17;
                            i15 += i17;
                        }
                        i13++;
                        i10 = -1;
                    }
                    if (i12 == i15) {
                        break;
                    }
                    fileInputStream.getChannel().position(i15);
                    if (z11) {
                        break;
                    }
                    i12 = i15;
                    i10 = -1;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    z10 = true;
                    try {
                        rk4.g(th, true);
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e10) {
                                e = e10;
                                rk4.g(e, z10);
                                return sparseIntArray;
                            }
                        }
                        return sparseIntArray;
                    } catch (Throwable th3) {
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception e11) {
                                rk4.g(e11, true);
                            }
                        }
                        throw th3;
                    }
                }
            }
            sparseIntArray.put(a5, i11);
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            fileInputStream.close();
        } catch (Exception e12) {
            e = e12;
            z10 = true;
            rk4.g(e, z10);
            return sparseIntArray;
        }
        return sparseIntArray;
    }

    public static k3a U(float f10, int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new u6c(i11, i12, i13, i14, f10));
    }

    public static float U0(float f10) {
        if (f10 < 0.0f && !I.o()) {
            return -f10;
        }
        return f10;
    }

    public static void V(Context context) {
        if (O1 == null) {
            N1 = new TextPaint(1);
            Resources resources = context.getResources();
            O1 = resources.getDrawable(2131232831).mutate();
            P1 = resources.getDrawable(2131232832).mutate();
            p();
        }
        N1.setTextSize(cn.M(16.0f));
    }

    public static Paint V0(z6c z6cVar) {
        Paint c10;
        if (z6cVar != null && (c10 = z6cVar.c("paintDivider")) != null) {
            return c10;
        }
        return W0("paintDivider");
    }

    public static k3a W(int i10, int i11, int i12) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new a7c(i11, i12));
    }

    public static Paint W0(String str) {
        if (Objects.equals(str, "paintDivider")) {
            return h0;
        }
        int N02 = N0(str);
        if (N02 != 0) {
            return X.c(N02);
        }
        return (Paint) Xl.get(str);
    }

    public static k3a X(int i10, int i11, int i12, int i13) {
        z.setColor(-1);
        float f10 = i12;
        float f11 = i13;
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), a0(cn.M(f10), cn.M(f11), i10), new a7c(f10, f11));
    }

    public static Drawable X0(Context context, int i10, int i11) {
        if (context == null) {
            return null;
        }
        Drawable e10 = y50.e(context, i10);
        e10.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.MULTIPLY));
        return e10;
    }

    public static k3a Y(int i10, int i11, int i12, int i13, int i14) {
        z.setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i10}), null, new a7c(i11, i12, i13, i14));
    }

    public static Drawable Y0(Context context, int i10, int i11) {
        return X0(context, i10, v0(null, i11, false));
    }

    public static ShapeDrawable Z(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    public static android.graphics.drawable.Drawable Z0(boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.Z0(boolean):android.graphics.drawable.Drawable");
    }

    public static int a(float f10, float f11, int i10) {
        float[] P02 = P0(5);
        Color.colorToHSV(i10, P02);
        float f12 = P02[1];
        if (f12 > 0.1f && f12 < 0.9f) {
            P02[1] = igf.a(f12 + f10, 0.0f, 1.0f);
        }
        P02[2] = igf.a(P02[2] + f11, 0.0f, 1.0f);
        return Color.HSVToColor(Color.alpha(i10), P02);
    }

    public static ShapeDrawable a0(int i10, int i11, int i12) {
        float f10 = i10;
        float f11 = i11;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f11, f11, f11, f11}, null, null));
        shapeDrawable.getPaint().setColor(i12);
        return shapeDrawable;
    }

    public static int a1(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return i10 | (-16777216);
    }

    public static int b(int i10, int i11) {
        float[] P02 = P0(5);
        Color.colorToHSV(i11, P02);
        float f10 = P02[0];
        float f11 = P02[1];
        Color.colorToHSV(i10, P02);
        P02[0] = f10;
        P02[1] = cn.V1(P02[1], f11, 0.25f);
        return Color.HSVToColor(Color.alpha(i10), P02);
    }

    public static InsetDrawable b0(int i10, int i11) {
        float f10 = i10;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, null, null));
        shapeDrawable.getPaint().setColor(i11);
        shapeDrawable.getPaint().setShadowLayer(cn.O(2.0f), 0.0f, cn.O(0.33f), q1(Color.alpha(i11) / 255.0f, 285212672));
        return new InsetDrawable((Drawable) shapeDrawable, cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
    }

    public static String b1(y6c y6cVar) {
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (y6cVar == null || TextUtils.isEmpty(y6cVar.c) || y6cVar.c.equals("d")) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (y6cVar.i) {
            sb2.append("blur");
        }
        if (y6cVar.j) {
            if (sb2.length() > 0) {
                sb2.append("+");
            }
            sb2.append("motion");
        }
        int i10 = y6cVar.d;
        if (i10 == 0) {
            str3 = "https://attheme.org?slug=" + y6cVar.c;
        } else {
            String lowerCase = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i10 >> 16)) & 255), Integer.valueOf(((byte) (y6cVar.d >> 8)) & 255), Byte.valueOf((byte) (y6cVar.d & 255))).toLowerCase();
            int i11 = y6cVar.e;
            if (i11 != 0) {
                str = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i11 >> 16)) & 255), Integer.valueOf(((byte) (y6cVar.e >> 8)) & 255), Byte.valueOf((byte) (y6cVar.e & 255))).toLowerCase();
            } else {
                str = null;
            }
            int i12 = y6cVar.f;
            if (i12 != 0) {
                str2 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i12 >> 16)) & 255), Integer.valueOf(((byte) (y6cVar.f >> 8)) & 255), Byte.valueOf((byte) (y6cVar.f & 255))).toLowerCase();
            } else {
                str2 = null;
            }
            int i13 = y6cVar.g;
            if (i13 != 0) {
                str4 = String.format("%02x%02x%02x", Integer.valueOf(((byte) (i13 >> 16)) & 255), Integer.valueOf(((byte) (y6cVar.g >> 8)) & 255), Byte.valueOf((byte) (y6cVar.g & 255))).toLowerCase();
            }
            if (str != null) {
                if (str2 != null) {
                    if (str4 != null) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(lowerCase);
                        sb3.append("~");
                        sb3.append(str);
                        sb3.append("~");
                        sb3.append(str2);
                        lowerCase = y50.k(sb3, "~", str4);
                    } else {
                        lowerCase = lowerCase + "~" + str + "~" + str2;
                    }
                } else {
                    StringBuilder l10 = y50.l(pl4.r(lowerCase, "-", str), "&rotation=");
                    l10.append(y6cVar.h);
                    lowerCase = l10.toString();
                }
            }
            str3 = "https://attheme.org?slug=" + y6cVar.c + "&intensity=" + ((int) (y6cVar.k * 100.0f)) + "&bg_color=" + lowerCase;
        }
        if (sb2.length() > 0) {
            StringBuilder l11 = y50.l(str3, "&mode=");
            l11.append(sb2.toString());
            return l11.toString();
        }
        return str3;
    }

    public static void c(String str, Drawable drawable, int i10) {
        Vl.put(str, drawable);
        Wl.put(str, Integer.valueOf(i10));
    }

    public static k3a c0(int i10, int i11) {
        return d0(i10, i11, -1);
    }

    public static boolean c1() {
        if (P && I.m0 != null) {
            return true;
        }
        return false;
    }

    public static void d(int i10, Paint paint, String str) {
        Xl.put(str, paint);
        Yl.put(str, Integer.valueOf(i10));
    }

    public static defpackage.k3a d0(int r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.d0(int, int, int):k3a");
    }

    public static boolean d1(int i10) {
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        float f10 = P02[1];
        if (f10 > 0.1f && f10 < 0.9f) {
            return true;
        }
        return false;
    }

    public static void e(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        if (z10) {
            int i10 = gl;
            if (sparseIntArray.indexOfKey(i10) < 0) {
                sparseIntArray2.put(i10, q1(0.1f, -1));
            }
        }
        int[] iArr = Zl;
        int i11 = la;
        int i12 = sparseIntArray2.get(i11, iArr[i11]);
        int L12 = L1(sparseIntArray2);
        int i13 = il;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, t(i12, z10, false));
        }
        int i14 = jl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, t(i12, z10, true));
        }
        int i15 = kl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, t(L12, z10, false));
        }
        int i16 = ll;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            sparseIntArray2.put(i16, t(L12, z10, true));
        }
        int i17 = ml;
        if (sparseIntArray.indexOfKey(i17) < 0) {
            sparseIntArray2.put(i17, u(z10, false, true, i12));
        }
        int i18 = nl;
        if (sparseIntArray.indexOfKey(i18) < 0) {
            sparseIntArray2.put(i18, u(z10, true, true, L12));
        }
        int i19 = ol;
        if (sparseIntArray.indexOfKey(i19) < 0) {
            sparseIntArray2.put(i19, u(z10, false, false, i12));
        }
        int i20 = pl;
        if (sparseIntArray.indexOfKey(i20) < 0) {
            sparseIntArray2.put(i20, u(z10, true, false, L12));
        }
    }

    public static k3a e0(int i10, int i11) {
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i11}), new ColorDrawable(i10), new ColorDrawable(i10));
    }

    public static boolean e1(int i10) {
        if (dm.indexOfKey(i10) >= 0) {
            return true;
        }
        return false;
    }

    public static void f(SparseIntArray sparseIntArray, SparseIntArray sparseIntArray2, boolean z10) {
        int[] iArr = Zl;
        int i10 = la;
        int i11 = sparseIntArray2.get(i10, iArr[i10]);
        int L12 = L1(sparseIntArray2);
        int i12 = al;
        if (sparseIntArray.indexOfKey(i12) < 0) {
            sparseIntArray2.put(i12, v(i11, z10, false));
        }
        int i13 = bl;
        if (sparseIntArray.indexOfKey(i13) < 0) {
            sparseIntArray2.put(i13, v(L12, z10, true));
        }
        int i14 = cl;
        if (sparseIntArray.indexOfKey(i14) < 0) {
            sparseIntArray2.put(i14, w(i11, z10, false));
        }
        int i15 = dl;
        if (sparseIntArray.indexOfKey(i15) < 0) {
            sparseIntArray2.put(i15, w(L12, z10, true));
        }
        int i16 = fl;
        if (sparseIntArray.indexOfKey(i16) < 0) {
            int i17 = Lb;
            sparseIntArray2.put(i16, q1(0.2f, sparseIntArray2.get(i17, iArr[i17])));
        }
        if (z10) {
            int i18 = el;
            if (sparseIntArray.indexOfKey(i18) < 0) {
                int i19 = Jd;
                sparseIntArray2.put(i18, q1(0.2f, sparseIntArray2.get(i19, iArr[i19])));
            }
        }
    }

    public static oba f0(int i10, View view, View view2, z6c z6cVar) {
        return new oba(view, view2, new oqa(z6cVar), i10);
    }

    public static boolean f1() {
        c7c c7cVar = I;
        if (!c7cVar.W || c7cVar.c0 != n) {
            if (dm.indexOfKey(ye) < 0 && d0 <= 0 && TextUtils.isEmpty(e0)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void g(Drawable drawable) {
        boolean z10;
        int i10 = dm.get(sd);
        if ((drawable instanceof pu7) && i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 == 0) {
            i10 = 1073741824;
        }
        mqa mqaVar = X;
        mqaVar.i(3).c.a(i10);
        if (z10) {
            pu7 pu7Var = (pu7) drawable;
            Bitmap bitmap = pu7Var.h;
            int i11 = j5b.W;
            mqaVar.g(3, bitmap, new ef9(pu7Var, (byte) 15));
            ColorMatrix colorMatrix = new ColorMatrix();
            cn.i(colorMatrix, 2.5f);
            cn.p2(colorMatrix, 0.75f);
            mqaVar.f(3, colorMatrix, 64);
            return;
        }
        mqaVar.g(3, null, null);
        mqaVar.f(3, null, 255);
    }

    public static k3a g0(int i10, int i11, int i12) {
        OvalShape ovalShape = new OvalShape();
        float f10 = i10;
        ovalShape.resize(f10, f10);
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.getPaint().setColor(i11);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(ovalShape);
        shapeDrawable2.getPaint().setColor(-1);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i12}), shapeDrawable, shapeDrawable2);
    }

    public static boolean g1() {
        if (em != null) {
            return true;
        }
        return false;
    }

    public static void h() {
        Drawable drawable = b0;
        if (drawable != null) {
            i(drawable);
        }
    }

    public static k3a h0(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        float f10 = i10;
        float f11 = i11;
        float f12 = i12;
        float f13 = i13;
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setPadding(0, 0, 0, 0);
        shapeDrawable.getPaint().setColor(i14);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable2.getPaint().setColor(i16);
        shapeDrawable2.setPadding(0, 0, 0, 0);
        return new RippleDrawable(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i15}), shapeDrawable, shapeDrawable2);
    }

    public static boolean h1(z6c z6cVar) {
        if (z6cVar != null) {
            return z6cVar.e();
        }
        return xwa.B0;
    }

    public static void i(Drawable drawable) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f10;
        float f11;
        float f12;
        float f13;
        boolean z10;
        Bitmap bitmap;
        ef9 ef9Var;
        if (m2 == null) {
            return;
        }
        W = Z;
        Y = a0;
        boolean z11 = xwa.B0;
        int i17 = Wc;
        if (z11) {
            int v02 = v0(null, oa, false);
            int v03 = v0(null, ya, false);
            i11 = mr2.l(v03, v02);
            i12 = mr2.l(mr2.p(v03, Math.min(255, Color.alpha(v03) << 1)), v02);
            W = i11;
            Y = i12;
        } else {
            int indexOfKey = dm.indexOfKey(i17);
            if (indexOfKey >= 0) {
                i10 = dm.valueAt(indexOfKey);
            } else {
                i10 = W;
            }
            i11 = i10;
            int indexOfKey2 = dm.indexOfKey(Xc);
            if (indexOfKey2 >= 0) {
                i12 = dm.valueAt(indexOfKey2);
            } else {
                i12 = Y;
            }
        }
        mqa mqaVar = X;
        if (!z11 && ((((z10 = drawable instanceof pu7)) || (drawable instanceof BitmapDrawable)) && ml6.e(32))) {
            if (z10) {
                pu7 pu7Var = (pu7) drawable;
                bitmap = pu7Var.h;
                int i18 = j5b.W;
                ef9Var = new ef9(pu7Var, (byte) 15);
            } else if (drawable instanceof BitmapDrawable) {
                WeakReference weakReference = sm;
                if (weakReference != null && weakReference.get() == drawable) {
                    bitmap = tm;
                } else {
                    WeakReference weakReference2 = sm;
                    if (weakReference2 != null) {
                        weakReference2.clear();
                    }
                    sm = null;
                    if (drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
                        sm = new WeakReference(drawable);
                        int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
                        bitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
                        drawable.setBounds(0, 0, intrinsicWidth, 24);
                        ColorFilter colorFilter = drawable.getColorFilter();
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.3f);
                        cn.p2(colorMatrix, 0.94f);
                        drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        drawable.draw(new Canvas(bitmap));
                        drawable.setColorFilter(colorFilter);
                        Utilities.blurBitmap(bitmap, 3);
                        tm = bitmap;
                    } else {
                        tm = null;
                        bitmap = null;
                    }
                }
                ef9Var = null;
            } else {
                bitmap = null;
                ef9Var = null;
            }
            mqaVar.g(1, bitmap, ef9Var);
            mqaVar.g(2, bitmap, ef9Var);
            B1(-1, S3);
            B1(-1, B3);
            B1(-1, C3);
            B1(-1, D3);
            B1(-1, E3);
            m2.setColor(-1);
            n2.setColor(-1);
            o2.setColor(-1);
            m2.linkColor = -1;
            p2.setColor(-1);
            K2.setColor(-1);
            B1(-1, w4);
            B1(-1, k4);
            B1(-1, l4);
            B1(-1, o4);
            B1(-1, r4);
            B1(-1, s4);
            B1(-1, u4);
            B1(-1, t4);
            B1(-1, p4);
        } else {
            mqaVar.g(1, null, null);
            mqaVar.g(2, null, null);
            if (z11) {
                i15 = za;
                i13 = Aa;
                i14 = i15;
            } else {
                int i19 = Tc;
                int i20 = Uc;
                i13 = Vc;
                i14 = i19;
                i15 = i20;
            }
            C1(i14, S3);
            C1(i14, B3);
            C1(i14, C3);
            C1(i14, D3);
            C1(i14, E3);
            m2.setColor(v0(null, i14, false));
            n2.setColor(v0(null, i14, false));
            o2.setColor(v0(null, i14, false));
            m2.linkColor = v0(null, i15, false);
            p2.setColor(v0(null, i14, false));
            C1(i13, w4);
            C1(i13, k4);
            C1(i13, l4);
            C1(i13, o4);
            C1(i13, r4);
            C1(i13, s4);
            C1(i13, u4);
            C1(i13, t4);
            C1(i13, p4);
            TextPaint textPaint = K2;
            if (z11) {
                i16 = Ba;
            } else {
                i16 = yd;
            }
            textPaint.setColor(v0(null, i16, false));
            Drawable drawable2 = m4;
            if (z11) {
                C1(i13, drawable2);
                C1(i13, n4);
            } else {
                if (drawable2 != null) {
                    drawable2.setColorFilter(null);
                }
                Drawable drawable3 = n4;
                if (drawable3 != null) {
                    drawable3.setColorFilter(null);
                }
            }
        }
        mqaVar.i(1).c.a(i11);
        mqaVar.i(2).c.a(i12);
        if (mqaVar.a[0].g != null && (dm.indexOfKey(i17) < 0 || (drawable instanceof pu7) || (drawable instanceof BitmapDrawable))) {
            ColorMatrix colorMatrix2 = new ColorMatrix();
            if (drawable instanceof pu7) {
                float f14 = -0.06f;
                if (((pu7) drawable).s >= 0.0f) {
                    colorMatrix2.setSaturation(1.6f);
                    if (I.o()) {
                        f13 = 0.97f;
                    } else {
                        f13 = 0.92f;
                    }
                    cn.p2(colorMatrix2, f13);
                    if (I.o()) {
                        f14 = 0.12f;
                    }
                    cn.h(colorMatrix2, f14);
                } else {
                    colorMatrix2.setSaturation(1.1f);
                    if (I.o()) {
                        f12 = 0.4f;
                    } else {
                        f12 = 0.8f;
                    }
                    cn.p2(colorMatrix2, f12);
                    if (I.o()) {
                        f14 = 0.08f;
                    }
                    cn.h(colorMatrix2, f14);
                }
            } else {
                colorMatrix2.setSaturation(1.6f);
                if (I.o()) {
                    f10 = 0.9f;
                } else {
                    f10 = 0.84f;
                }
                cn.p2(colorMatrix2, f10);
                if (I.o()) {
                    f11 = -0.04f;
                } else {
                    f11 = 0.06f;
                }
                cn.h(colorMatrix2, f11);
            }
            mqaVar.f(1, colorMatrix2, 255);
            ColorMatrix colorMatrix3 = new ColorMatrix(colorMatrix2);
            cn.i(colorMatrix3, 0.26f);
            cn.p2(colorMatrix3, 0.92f);
            mqaVar.f(2, colorMatrix3, 255);
            return;
        }
        mqaVar.f(1, null, 255);
        mqaVar.f(2, null, 255);
    }

    public static boolean i0(c7c c7cVar, b7c b7cVar, boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (b7cVar == null || c7cVar == null || c7cVar.f0 == null) {
            return false;
        }
        int i10 = b7cVar.a;
        if (i10 == c7cVar.c0) {
            z11 = true;
        } else {
            z11 = false;
        }
        c7cVar.e0.remove(i10);
        c7cVar.f0.remove(b7cVar);
        TLRPC.TL_theme tL_theme = b7cVar.r;
        if (tL_theme != null) {
            c7cVar.g0.remove(tL_theme.id);
        }
        y6c y6cVar = b7cVar.y;
        if (y6cVar != null) {
            y6cVar.a();
        }
        if (z11) {
            c7cVar.u(((b7c) c7cVar.f0.get(0)).a);
        }
        if (z10) {
            y1(c7cVar, true, false, false, false, false);
            if (b7cVar.r != null) {
                cq7 w12 = cq7.w1(b7cVar.t);
                if (z11 && c7cVar == J) {
                    z12 = true;
                }
                w12.O4(c7cVar, b7cVar, z12, true);
            }
        }
        return z11;
    }

    public static boolean i1() {
        return I.o();
    }

    public static void j(boolean z10, boolean z11) {
        if (i2 != null && g3 != null && !z10) {
            E2.setColor(v0(null, ud, false));
            D2.setColor(v0(null, td, false));
            K2.setColor(v0(null, yd, false));
            S1.setColor(v0(null, we, false));
            T1.setColor(v0(null, xc, false));
            U1.setColor(v0(null, xe, false));
            Z1.setColor(v0(null, qd, false));
            Paint paint = a2;
            int i10 = ja;
            paint.setColor(v0(null, i10, false));
            b2.setColor(v0(null, i10, false));
            TextPaint textPaint = m2;
            int i11 = Tc;
            textPaint.setColor(v0(null, i11, false));
            n2.setColor(v0(null, i11, false));
            o2.setColor(v0(null, i11, false));
            m2.linkColor = v0(null, Uc, false);
            p2.setColor(v0(null, i11, false));
            Z2.setColor(v0(null, A6, false));
            Paint paint2 = d2;
            int i12 = De;
            paint2.setColor(v0(null, i12, false));
            c2.setColor(v0(null, hd, false));
            C1(Vd, b3);
            qg7 qg7Var = g3;
            int i13 = la;
            C1(i13, qg7Var);
            qg7 qg7Var2 = h3;
            int i14 = Oc;
            C1(i14, qg7Var2);
            C1(i13, k3);
            C1(i14, l3);
            C1(ub, s3);
            C1(vb, t3);
            Drawable drawable = u3;
            int i15 = wb;
            C1(i15, drawable);
            Drawable drawable2 = v3;
            int i16 = xb;
            C1(i16, drawable2);
            C1(i15, w3);
            C1(i16, x3);
            Drawable drawable3 = z3;
            int i17 = dd;
            C1(i17, drawable3);
            C1(i17, A3);
            C1(i11, B3);
            C1(i11, C3);
            C1(i11, D3);
            C1(i11, E3);
            C1(i11, F3);
            Drawable drawable4 = k4;
            int i18 = Vc;
            C1(i18, drawable4);
            C1(i18, l4);
            C1(i18, o4);
            C1(i18, r4);
            C1(i18, s4);
            Drawable drawable5 = u4;
            int i19 = ad;
            C1(i19, drawable5);
            C1(i18, t4);
            C1(i18, p4);
            Drawable drawable6 = G3;
            int i20 = id;
            C1(i20, drawable6);
            Drawable drawable7 = H3;
            int i21 = jd;
            C1(i21, drawable7);
            Drawable drawable8 = I3;
            int i22 = Cb;
            C1(i22, drawable8);
            Drawable drawable9 = J3;
            int i23 = Db;
            C1(i23, drawable9);
            C1(i20, K3);
            C1(i21, L3);
            C1(i22, M3);
            C1(i23, N3);
            C1(i20, O3);
            C1(i21, P3);
            C1(i22, Q3);
            C1(i23, R3);
            Drawable drawable10 = T3;
            int i24 = kd;
            C1(i24, drawable10);
            C1(i11, S3);
            C1(i24, U3);
            C1(i24, V3);
            C1(ld, W3);
            C1(md, X3);
            C1(Eb, Y3);
            C1(Fb, Z3);
            C1(nd, a4);
            Drawable drawable11 = c4;
            int i25 = Gb;
            C1(i25, drawable11);
            Drawable drawable12 = b4;
            int i26 = od;
            C1(i26, drawable12);
            C1(rd, d4);
            C1(Zc, e4);
            C1(i19, f4);
            Drawable drawable13 = g4;
            int i27 = sf;
            C1(i27, drawable13);
            C1(i27, h4);
            C1(i27, i4);
            C1(i26, v4);
            C1(i18, w4);
            C1(i26, x4);
            Drawable drawable14 = y4;
            int i28 = nf;
            C1(i28, drawable14);
            C1(i28, z4);
            for (int i29 = 0; i29 < 2; i29++) {
                C1(i26, A4[i29]);
                C1(pd, B4[i29]);
                C1(i25, C4[i29]);
                C1(Hb, D4[i29]);
            }
            C1(tb, I4);
            Drawable drawable15 = J4;
            int i30 = l7;
            C1(i30, drawable15);
            C1(ka, K4);
            C1(i30, P4);
            Drawable drawable16 = Q4;
            int i31 = mj;
            C1(i31, drawable16);
            C1(i30, R4);
            C1(i31, S4);
            int i32 = 0;
            while (true) {
                tkb[] tkbVarArr = o3;
                if (i32 >= tkbVarArr.length) {
                    break;
                }
                C1(j9, tkbVarArr[i32]);
                i32++;
            }
            for (int i33 = 0; i33 < 5; i33++) {
                Drawable[][] drawableArr = O4;
                A1(drawableArr[i33][0], v0(null, Te, false), false);
                A1(drawableArr[i33][0], v0(null, fd, false), true);
                A1(drawableArr[i33][1], v0(null, Ue, false), false);
                A1(drawableArr[i33][1], v0(null, gd, false), true);
            }
            Drawable[] drawableArr2 = N4;
            A1(drawableArr2[0], v0(null, cf, false), false);
            A1(drawableArr2[0], v0(null, df, false), true);
            A1(drawableArr2[1], v0(null, Bc, false), false);
            A1(drawableArr2[1], v0(null, Cc, false), true);
            Drawable[] drawableArr3 = M4;
            B1(v0(null, bf, false), drawableArr3[0]);
            B1(v0(null, Ac, false), drawableArr3[1]);
            Drawable[] drawableArr4 = G4;
            B1(v0(null, vd, false), drawableArr4[0]);
            B1(v0(null, Ib, false), drawableArr4[1]);
            Drawable[] drawableArr5 = H4;
            B1(v0(null, i20, false), drawableArr5[0]);
            B1(v0(null, i22, false), drawableArr5[1]);
            C1(Ee, c3);
            C1(i12, d3);
            int i34 = -1;
            if (v0(null, kc, false) == -1) {
                i34 = v0(null, lb, false);
            }
            B1(i34, E4[1]);
            B1(i34, F4[1]);
            B1(v0(null, X9, false), L4);
            if (!z11 && !b) {
                h();
                g(b0);
            } else if (xwa.B0 && !b) {
                h();
            }
        }
    }

    public static c7c j0(File file, String str, TLRPC.TL_theme tL_theme) {
        String[] split;
        try {
            c7c c7cVar = new c7c();
            c7cVar.a = str;
            c7cVar.J = tL_theme;
            c7cVar.b = file.getAbsolutePath();
            c7cVar.I = yuc.w0;
            String[] strArr = new String[1];
            D(T0(new File(c7cVar.b), null, strArr), c7cVar);
            if (!TextUtils.isEmpty(strArr[0])) {
                String str2 = strArr[0];
                c7cVar.c = uhd.d(str2).getAbsolutePath();
                Uri parse = Uri.parse(str2);
                c7cVar.e = parse.getQueryParameter("slug");
                String queryParameter = parse.getQueryParameter("mode");
                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                    for (int i10 = 0; i10 < split.length; i10++) {
                        if ("blur".equals(split[i10])) {
                            c7cVar.h = true;
                        } else if ("motion".equals(split[i10])) {
                            c7cVar.n = true;
                        }
                    }
                }
                String queryParameter2 = parse.getQueryParameter("intensity");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    try {
                        String queryParameter3 = parse.getQueryParameter("bg_color");
                        if (!TextUtils.isEmpty(queryParameter3)) {
                            c7cVar.r = Integer.parseInt(queryParameter3.substring(0, 6), 16) | (-16777216);
                            if (queryParameter3.length() >= 13 && cn.U1(queryParameter3.charAt(6))) {
                                c7cVar.s = Integer.parseInt(queryParameter3.substring(7, 13), 16) | (-16777216);
                            }
                            if (queryParameter3.length() >= 20 && cn.U1(queryParameter3.charAt(13))) {
                                c7cVar.w = Integer.parseInt(queryParameter3.substring(14, 20), 16) | (-16777216);
                            }
                            if (queryParameter3.length() == 27 && cn.U1(queryParameter3.charAt(20))) {
                                c7cVar.x = Integer.parseInt(queryParameter3.substring(21), 16) | (-16777216);
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        String queryParameter4 = parse.getQueryParameter("rotation");
                        if (!TextUtils.isEmpty(queryParameter4)) {
                            c7cVar.y = Utilities.z(queryParameter4).intValue();
                        }
                    } catch (Exception unused2) {
                    }
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        c7cVar.H = Utilities.z(queryParameter2).intValue();
                    }
                    if (c7cVar.H == 0) {
                        c7cVar.H = 50;
                    }
                }
                return c7cVar;
            }
            e0 = null;
            return c7cVar;
        } catch (Exception e10) {
            rk4.g(e10, true);
            return null;
        }
    }

    public static boolean j1() {
        return !I.o();
    }

    public static void k() {
        Paint paint = h0;
        if (paint == null) {
            return;
        }
        paint.setColor(v0(null, X6, false));
        j0.setColor(v0(null, E6, false));
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = o0;
            int length = drawableArr.length;
            int i11 = D7;
            if (i10 < length) {
                C1(i11, drawableArr[i10]);
                i10++;
            } else {
                vi9 vi9Var = s1;
                vi9Var.d0 = true;
                int i12 = G7;
                vi9Var.M(v0(null, i12, true), "Arrow1");
                s1.M(v0(null, i12, true), "Arrow2");
                s1.M(v0(null, i11, true), "Box2");
                s1.M(v0(null, i11, true), "Box1");
                s1.j();
                A1 = false;
                s1.F(true);
                vi9 vi9Var2 = v1;
                vi9Var2.d0 = true;
                int i13 = Y8;
                vi9Var2.M(v0(null, i13, true), "Arrow");
                v1.M(v0(null, i13, true), "Line");
                v1.j();
                vi9 vi9Var3 = w1;
                vi9Var3.d0 = true;
                vi9Var3.M(v0(null, i13, true), "Arrow");
                w1.M(v0(null, i13, true), "Line");
                w1.j();
                vi9 vi9Var4 = x1;
                vi9Var4.d0 = true;
                int i14 = W8;
                vi9Var4.M(v0(null, i14, true), "Line 1");
                x1.M(v0(null, i14, true), "Line 2");
                x1.M(v0(null, i14, true), "Line 3");
                x1.M(v0(null, i13, true), "Cup Red");
                x1.M(v0(null, i13, true), "Box");
                x1.j();
                z1 = false;
                vi9 vi9Var5 = t1;
                vi9Var5.d0 = true;
                vi9Var5.M(v0(null, i14, true), "Arrow");
                t1.M(v0(null, i13, true), "Box2");
                t1.M(v0(null, i13, true), "Box1");
                t1.j();
                y1 = false;
                vi9 vi9Var6 = u1;
                vi9Var6.d0 = true;
                vi9Var6.M(v0(null, i13, true), "Arrow1");
                u1.M(v0(null, X8, true), "Arrow2");
                u1.M(v0(null, i13, true), "Box2");
                u1.M(v0(null, i13, true), "Box1");
                u1.j();
                int v02 = v0(null, A6, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                p3 = new PorterDuffColorFilter(v02, mode);
                q3 = new PorterDuffColorFilter(v0(null, Qc, false), mode);
                e19.d().b();
                return;
            }
        }
    }

    public static Paint k0(int i10) {
        Paint paint = xm;
        if (paint.getColor() != i10) {
            paint.setColor(i10);
        }
        return paint;
    }

    public static boolean k1(b7c b7cVar) {
        c7c c7cVar = b7cVar.b;
        if (c7cVar != null) {
            if (c7cVar.k().equals("Blue") && b7cVar.a == 99) {
                return true;
            }
            if (b7cVar.b.k().equals("Day") && b7cVar.a == 9) {
                return true;
            }
            if ((b7cVar.b.k().equals("Night") || b7cVar.b.k().equals("Dark Blue")) && b7cVar.a == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void l(boolean z10) {
        c7c c7cVar;
        if (M == null) {
            if (z10) {
                c7c c7cVar2 = I;
                c7c c7cVar3 = J;
                if (c7cVar2 != c7cVar3) {
                    if (c7cVar2 == null || (c7cVar3 != null && c7cVar2.o() != J.o())) {
                        R = true;
                        i = SystemClock.elapsedRealtime();
                        Q = true;
                        K1(J, true, -1, null);
                        Q = false;
                        return;
                    }
                    return;
                }
                return;
            }
            c7c c7cVar4 = K;
            if (c7cVar4 != null && c7cVar4.o() && o != 0 && (c7cVar = L) != null) {
                c7cVar4 = c7cVar;
            }
            c7c c7cVar5 = I;
            if (c7cVar5 != c7cVar4) {
                if (c7cVar5 == null || (c7cVar4 != null && c7cVar5.o() != c7cVar4.o())) {
                    R = false;
                    i = SystemClock.elapsedRealtime();
                    Q = true;
                    K1(c7cVar4, true, -1, null);
                    Q = false;
                }
            }
        }
    }

    public static Bitmap l0(String str, TLRPC.Document document, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        wu5 c10 = wu5.c(str);
        ohd d10 = did.d(str);
        if (d10 == null && document != null) {
            mk4.I(yuc.w0);
            File M10 = mk4.M(document, null, true, true);
            if (M10.exists()) {
                d10 = did.e(c10, new zqb(M10, (byte) 2));
            }
        }
        if (d10 != null) {
            return d10.a;
        }
        int i10 = yuc.w0;
        o6c o6cVar = new o6c(z10, str, (byte) 0);
        ov3 ov3Var = aid.e;
        cn.g3(new vcc(i10, str, o6cVar, (byte) 10));
        return null;
    }

    public static void l1(int i10, boolean z10) {
        boolean[] zArr = C;
        if (!zArr[i10]) {
            if ((z10 || Math.abs((System.currentTimeMillis() / 1000) - D[i10]) >= 3600) && yuc.h(i10).o()) {
                zArr[i10] = true;
                TLMethod_account_getThemes tLMethod_account_getThemes = new TLMethod_account_getThemes();
                tLMethod_account_getThemes.format = "android";
                if (!i57.e0(i10).E0.isEmpty()) {
                    tLMethod_account_getThemes.hash = E[i10];
                }
                if (e41.a) {
                    Log.i("theme", "loading remote themes, hash " + tLMethod_account_getThemes.hash);
                }
                ConnectionsManager.getInstance(i10).sendRequest(tLMethod_account_getThemes, new zy0(i10, (byte) 6));
            }
        }
    }

    public static void m(Paint paint) {
        paint.setShadowLayer(cn.O(1.0f), 0.0f, cn.O(0.33f), a);
    }

    public static ColorFilter m0(z6c z6cVar) {
        if (z6cVar != null) {
            return z6cVar.b();
        }
        return p3;
    }

    public static Bitmap m1(FileInputStream fileInputStream, int i10) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            long j10 = i10;
            fileInputStream.getChannel().position(j10);
            BitmapFactory.decodeStream(fileInputStream, null, options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                Point point = cn.q;
                long j11 = (point.x << 1) * point.y;
                int i11 = 1;
                while ((options.outWidth / i11) * (options.outHeight / i11) > j11) {
                    i11 <<= 1;
                }
                options.inJustDecodeBounds = false;
                options.inSampleSize = i11;
                fileInputStream.getChannel().position(j10);
                return BitmapFactory.decodeStream(fileInputStream, null, options);
            }
            try {
                fileInputStream.close();
            } catch (Exception unused) {
            }
            return null;
        } catch (Throwable th2) {
            try {
                rk4.g(th2, true);
                try {
                    fileInputStream.close();
                } catch (Exception unused2) {
                }
                return null;
            } finally {
                try {
                    fileInputStream.close();
                } catch (Exception unused3) {
                }
            }
        }
    }

    public static void n() {
        if (y0 == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = j9;
            int i12 = a9;
            int i13 = T8;
            int i14 = R8;
            if (i10 < 2) {
                y0[i10].setColor(v0(null, i14, false));
                z0[i10].setColor(v0(null, i13, false));
                TextPaint textPaint = C0[i10];
                int v02 = v0(null, i12, false);
                textPaint.linkColor = v02;
                textPaint.setColor(v02);
                E0[i10].setColor(v0(null, i11, false));
                i10++;
            } else {
                A0.setColor(v0(null, i14, false));
                B0.setColor(v0(null, i13, false));
                TextPaint textPaint2 = D0;
                int v03 = v0(null, g9, false);
                textPaint2.linkColor = v03;
                textPaint2.setColor(v03);
                r0.setColor(v0(null, n9, false));
                s0.setColor(v0(null, m9, false));
                F0.setColor(v0(null, k9, false));
                G0.setColor(v0(null, l9, false));
                TextPaint textPaint3 = H0;
                int i15 = Rl;
                textPaint3.setColor(v0(null, i15, false));
                TextPaint textPaint4 = I0;
                int i16 = Q8;
                textPaint4.setColor(v0(null, i16, false));
                J0.setColor(v0(null, i16, false));
                TextPaint textPaint5 = K0;
                int i17 = Z8;
                textPaint5.setColor(v0(null, i17, false));
                L0.setColor(v0(null, i17, false));
                Paint paint = t0;
                int i18 = O8;
                paint.setColor(v0(null, i18, false));
                Paint paint2 = v0;
                int i19 = P8;
                paint2.setColor(v0(null, i19, false));
                w0.setColor(v0(null, i11, false));
                u0.setColor(v0(null, r9, false));
                M0.setColor(v0(null, j6, false));
                N0.setColor(v0(null, u6, false));
                C1(U8, X0);
                Drawable drawable = Y0;
                int i20 = V8;
                C1(i20, drawable);
                C1(o9, Q0);
                C1(A6, P0);
                Drawable drawable2 = S0;
                int i21 = p9;
                C1(i21, drawable2);
                C1(i21, T0);
                C1(q9, U0);
                C1(s9, V0);
                C1(i20, h1);
                C1(i20, i1);
                C1(i15, j1);
                C1(i20, W0);
                Drawable drawable3 = Z0;
                int i22 = v9;
                C1(i22, drawable3);
                C1(i22, a1);
                C1(i22, b1);
                C1(i18, k1);
                C1(T5, l1);
                C1(ik, m1);
                C1(i19, n1);
                C1(i19, o1);
                C1(i19, p1);
                C1(i12, r1);
                C1(t9, c1);
                C1(u9, g1);
                C1(u8, q1);
                cba cbaVar = d1;
                int i23 = d9;
                C1(i23, cbaVar);
                C1(i23, e1);
                C1(i23, f1);
                return;
            }
        }
    }

    public static i70 n0(qh7 qh7Var) {
        HashMap hashMap = Y4;
        if (hashMap != null && qh7Var != null) {
            return (i70) hashMap.get(qh7Var);
        }
        return null;
    }

    public static void n1(boolean r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.n1(boolean):void");
    }

    public static void o() {
        c7c c7cVar;
        c7c c7cVar2 = M;
        if (c7cVar2 == null) {
            return;
        }
        O = false;
        if (R && (c7cVar = J) != null) {
            q(c7cVar, true, true);
        } else if (!P) {
            q(c7cVar2, true, false);
        }
        P = false;
        M = null;
        B(false);
    }

    public static File o0(String str) {
        long j10;
        File file = new File(a.h(), str);
        try {
            InputStream open = a.b.getAssets().open(str);
            j10 = open.available();
            open.close();
        } catch (Exception e10) {
            rk4.g(e10, true);
            j10 = 0;
        }
        if (!file.exists() || (j10 != 0 && file.length() != j10)) {
            try {
                InputStream open2 = a.b.getAssets().open(str);
                Typeface typeface = cn.a;
                cn.D(open2, new FileOutputStream(file));
                open2.close();
            } catch (Exception e11) {
                rk4.g(e11, true);
            }
        }
        return file;
    }

    public static Drawable o1(y6c y6cVar, String str, int i10, boolean z10, TLRPC.Document document, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        Drawable drawable;
        pq2 F10 = F(I, y6cVar, dm, str, e0, d0, i10, S, z11, O, P, z10, document, false);
        Boolean bool = (Boolean) F10.d;
        if (bool != null) {
            z12 = bool.booleanValue();
        } else {
            z12 = f0;
        }
        f0 = z12;
        Boolean bool2 = (Boolean) F10.e;
        if (bool2 != null) {
            z13 = bool2.booleanValue();
        } else {
            z13 = g0;
        }
        g0 = z13;
        Boolean bool3 = (Boolean) F10.f;
        if (bool3 != null) {
            z14 = bool3.booleanValue();
        } else {
            z14 = V;
        }
        V = z14;
        Drawable drawable2 = (Drawable) F10.b;
        if (drawable2 != null) {
            drawable = drawable2;
        } else {
            drawable = b0;
        }
        b0 = drawable;
        int[] q10 = cn.q(drawable2);
        int i11 = q10[0];
        Z = i11;
        W = i11;
        int i12 = q10[1];
        a0 = i12;
        Y = i12;
        h();
        return drawable2;
    }

    public static void p() {
        if (O1 == null) {
            return;
        }
        N1.setColor(v0(null, A6, false));
        N1.linkColor = v0(null, D6, false);
        C1(ii, O1);
        C1(ji, P1);
    }

    public static String p0(TLRPC.ThemeSettings themeSettings) {
        if (themeSettings == null) {
            return null;
        }
        TLRPC.BaseTheme baseTheme = themeSettings.base_theme;
        if (baseTheme instanceof TLRPC.TL_baseThemeClassic) {
            return "Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeDay) {
            return "Day";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeTinted) {
            return "Dark Blue";
        }
        if (baseTheme instanceof TLRPC.TL_baseThemeArctic) {
            return "Arctic Blue";
        }
        if (!(baseTheme instanceof TLRPC.TL_baseThemeNight)) {
            return null;
        }
        return "Night";
    }

    public static void p1(int i10, int i11, int... iArr) {
        for (int i12 : iArr) {
            um[i12] = (i10 << 16) | i11;
        }
    }

    public static void q(c7c c7cVar, boolean z10, boolean z11) {
        SparseIntArray T02;
        String[] split;
        boolean z12;
        if (c7cVar != null) {
            om++;
            ThemeEditorView themeEditorView = ThemeEditorView.p;
            if (themeEditorView != null) {
                themeEditorView.a();
            }
            try {
                if (c7cVar.b == null && c7cVar.d == null) {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit = cq7.g1().edit();
                        edit.remove("theme");
                        edit.commit();
                    }
                    cm.clear();
                    d0 = 0;
                    e0 = null;
                    b0 = null;
                    c0 = null;
                } else {
                    if (!z11 && z10) {
                        SharedPreferences.Editor edit2 = cq7.g1().edit();
                        edit2.putString("theme", c7cVar.k());
                        edit2.apply();
                    }
                    String[] strArr = new String[1];
                    String str = c7cVar.d;
                    if (str != null) {
                        T02 = T0(null, str, null);
                        cm = T02;
                    } else {
                        T02 = T0(new File(c7cVar.b), null, strArr);
                        cm = T02;
                    }
                    d0 = T02.get(a5, -1);
                    if (!TextUtils.isEmpty(strArr[0])) {
                        String str2 = strArr[0];
                        e0 = str2;
                        String absolutePath = uhd.d(str2).getAbsolutePath();
                        try {
                            String str3 = c7cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(c7cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        c7cVar.c = absolutePath;
                        Uri parse = Uri.parse(e0);
                        c7cVar.e = parse.getQueryParameter("slug");
                        String queryParameter = parse.getQueryParameter("mode");
                        if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                            for (int i10 = 0; i10 < split.length; i10++) {
                                if ("blur".equals(split[i10])) {
                                    c7cVar.h = true;
                                } else if ("motion".equals(split[i10])) {
                                    c7cVar.n = true;
                                }
                            }
                        }
                        Utilities.z(parse.getQueryParameter("intensity"));
                        c7cVar.y = 45;
                        try {
                            String queryParameter2 = parse.getQueryParameter("bg_color");
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                c7cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                if (queryParameter2.length() >= 13 && cn.U1(queryParameter2.charAt(6))) {
                                    c7cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                }
                                if (queryParameter2.length() >= 20 && cn.U1(queryParameter2.charAt(13))) {
                                    c7cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                }
                                if (queryParameter2.length() == 27 && cn.U1(queryParameter2.charAt(20))) {
                                    c7cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        try {
                            String queryParameter3 = parse.getQueryParameter("rotation");
                            if (!TextUtils.isEmpty(queryParameter3)) {
                                c7cVar.y = Utilities.z(queryParameter3).intValue();
                            }
                        } catch (Exception unused3) {
                        }
                    } else {
                        try {
                            if (c7cVar.c != null) {
                                new File(c7cVar.c).delete();
                            }
                        } catch (Exception unused4) {
                        }
                        c7cVar.c = null;
                        e0 = null;
                    }
                }
                if (!z11 && M == null) {
                    K = c7cVar;
                    if (I == J) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        T = 2000;
                        U = SystemClock.elapsedRealtime();
                        cn.h3(new sy6((byte) 3), 2100L);
                    }
                }
                I = c7cVar;
                s1(false, false);
            } catch (Exception e10) {
                rk4.g(e10, true);
            }
            if (M == null && z10 && !Q) {
                cq7.w1(c7cVar.I).O4(c7cVar, c7cVar.i(false), z11, false);
            }
        }
    }

    public static Drawable q0() {
        Drawable r02 = r0();
        if (r02 == null && d != null) {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Utilities.i.b(new eu3(countDownLatch, (byte) 1));
            try {
                countDownLatch.await();
            } catch (Exception e10) {
                rk4.g(e10, true);
            }
            return r0();
        }
        return r02;
    }

    public static int q1(float f10, int i10) {
        if (f10 == 1.0f) {
            return i10;
        }
        return mr2.p(i10, igf.b((int) (Color.alpha(i10) * f10), 0, 255));
    }

    public static c7c r(File file, String str, TLRPC.TL_theme tL_theme, boolean z10) {
        File file2;
        String str2;
        try {
            if (!str.toLowerCase().endsWith(".attheme")) {
                str = str.concat(".attheme");
            }
            if (z10) {
                v28.e().k(v28.D4, new Object[0]);
                c7c c7cVar = new c7c();
                c7cVar.a = str;
                c7cVar.J = tL_theme;
                c7cVar.b = file.getAbsolutePath();
                c7cVar.I = yuc.w0;
                M = B0();
                O = true;
                P = false;
                q(c7cVar, false, false);
                return c7cVar;
            }
            if (tL_theme != null) {
                str2 = "remote" + tL_theme.id;
                file2 = new File(a.h(), str2.concat(".attheme"));
            } else {
                file2 = new File(a.h(), str);
                str2 = str;
            }
            if (!cn.E(file, file2)) {
                o();
                return null;
            }
            M = null;
            O = false;
            P = false;
            HashMap hashMap = H;
            c7c c7cVar2 = (c7c) hashMap.get(str2);
            if (c7cVar2 == null) {
                c7cVar2 = new c7c();
                c7cVar2.a = str;
                c7cVar2.I = yuc.w0;
                ArrayList arrayList = F;
                arrayList.add(c7cVar2);
                G.add(c7cVar2);
                Collections.sort(arrayList, new zea((byte) 16));
            } else {
                hashMap.remove(str2);
            }
            c7cVar2.J = tL_theme;
            c7cVar2.b = file2.getAbsolutePath();
            hashMap.put(c7cVar2.k(), c7cVar2);
            x1(true, false);
            q(c7cVar2, true, false);
            return c7cVar2;
        } catch (Exception e10) {
            rk4.g(e10, true);
            return null;
        }
    }

    public static Drawable r0() {
        Drawable drawable = c0;
        if (drawable != null) {
            return drawable;
        }
        return b0;
    }

    public static int r1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.r1():int");
    }

    public static int s(int i10, int i11) {
        float alpha = Color.alpha(i11) / 255.0f;
        float alpha2 = Color.alpha(i10) / 255.0f;
        float f10 = 1.0f - alpha;
        float f11 = (alpha2 * f10) + alpha;
        if (f11 == 0.0f) {
            return 0;
        }
        return Color.argb((int) (255.0f * f11), (int) ((((Color.red(i10) * alpha2) * f10) + (Color.red(i11) * alpha)) / f11), (int) ((((Color.green(i10) * alpha2) * f10) + (Color.green(i11) * alpha)) / f11), (int) ((((Color.blue(i10) * alpha2) * f10) + (Color.blue(i11) * alpha)) / f11));
    }

    public static tkb s0(int i10) {
        if (i10 < 0 || i10 > 5) {
            return null;
        }
        tkb[] tkbVarArr = o3;
        tkb tkbVar = tkbVarArr[i10];
        if (tkbVar != null) {
            return tkbVar;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                tkbVarArr[5] = new vl2();
                            }
                        } else {
                            tkbVarArr[4] = new p3a(true);
                        }
                    } else {
                        tkbVarArr[3] = new qw8(null, true);
                    }
                } else {
                    tkbVarArr[2] = new spa(true);
                }
            } else {
                tkbVarArr[1] = new vl2(true);
            }
        } else {
            tkbVarArr[0] = new wrc(true);
        }
        tkb tkbVar2 = tkbVarArr[i10];
        tkbVar2.d();
        tkbVar2.b(v0(null, j9, false));
        return tkbVar2;
    }

    public static void s1(boolean z10, boolean z11) {
        boolean z12;
        SparseIntArray clone = cm.clone();
        b7c i10 = I.i(false);
        if (i10 != null) {
            z12 = i10.d(cm, clone);
        } else {
            z12 = true;
        }
        f(cm, clone, I.o());
        e(cm, clone, I.o());
        fm = z12;
        dm = clone;
        if (!z11) {
            t1(!(LaunchActivity.R() instanceof wx1));
        }
        k();
        n();
        p();
        j(false, z10);
        cn.g3(new ns3((byte) 5, !O));
    }

    public static int t(int i10, boolean z10, boolean z11) {
        int i11;
        float f10;
        if (z10) {
            if (z11) {
                f10 = 0.22f;
            } else {
                f10 = 0.12f;
            }
            return q1(f10, -1);
        }
        if (z11) {
            i11 = -3813931;
        } else {
            i11 = -1972501;
        }
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        if (P02[1] > 0.02f) {
            return b(i11, i10);
        }
        return i11;
    }

    public static int t0(int i10) {
        return v0(null, i10, false);
    }

    public static void t1(boolean z10) {
        Drawable drawable = b0;
        if (drawable instanceof pu7) {
            S = ((pu7) drawable).g;
        } else {
            S = 0;
        }
        b0 = null;
        c0 = null;
        n1(z10);
    }

    public static int u(boolean z10, boolean z11, boolean z12, int i10) {
        int i11;
        float f10;
        if (z10) {
            if (z12) {
                f10 = 0.62f;
            } else {
                f10 = 0.18f;
            }
            return q1(f10, -1);
        }
        if (z12) {
            i11 = -6380376;
        } else {
            i11 = -2565928;
        }
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        if (z11 && P02[1] > 0.02f) {
            return b(i11, i10);
        }
        return i11;
    }

    public static int u0(int i10, z6c z6cVar) {
        Integer x02;
        if (z6cVar != null) {
            if (z6cVar.e() && (x02 = x0(i10, z6cVar)) != null) {
                return x02.intValue();
            }
            return z6cVar.h(i10);
        }
        return v0(null, i10, false);
    }

    public static void u1(boolean z10) {
        if (z10) {
            P = false;
            t1(true);
            return;
        }
        I.v(null);
    }

    public static int v(int i10, boolean z10, boolean z11) {
        float f10;
        if (z10 && z11) {
            return q1(0.07f, -1);
        }
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        if (z10) {
            P02[2] = Math.min(1.0f, P02[2] + 0.07f);
            if (z11) {
                P02[1] = Math.min(1.0f, P02[1] + 0.02f);
            }
        } else {
            float f11 = P02[2];
            if (z11) {
                f10 = 0.06f;
            } else {
                f10 = 0.03f;
            }
            P02[2] = Math.max(0.0f, f11 - f10);
            if (z11) {
                float f12 = P02[1];
                if (f12 > 0.02f) {
                    P02[1] = Math.min(1.0f, f12 + 0.02f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), P02);
    }

    public static int v0(boolean[] zArr, int i10, boolean z10) {
        SparseIntArray sparseIntArray;
        int indexOfKey;
        Integer x02;
        if (xwa.B0 && (x02 = x0(i10, null)) != null) {
            return x02.intValue();
        }
        if (!z10 && (sparseIntArray = em) != null && (indexOfKey = sparseIntArray.indexOfKey(i10)) >= 0) {
            return em.valueAt(indexOfKey);
        }
        return w0(dm, i10, zArr);
    }

    public static void v1() {
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("selectedAutoNightType", o);
        edit.putBoolean("autoNightScheduleByLocation", p);
        edit.putFloat("autoNightBrighnessThreshold", q);
        edit.putInt("autoNightDayStartTime", r);
        edit.putInt("autoNightDayEndTime", s);
        edit.putInt("autoNightSunriseTime", v);
        edit.putString("autoNightCityName", w);
        edit.putInt("autoNightSunsetTime", t);
        edit.putLong("autoNightLocationLatitude3", Double.doubleToRawLongBits(x));
        edit.putLong("autoNightLocationLongitude3", Double.doubleToRawLongBits(y));
        edit.putInt("autoNightLastSunCheckDay", u);
        c7c c7cVar = J;
        if (c7cVar != null) {
            edit.putString("nighttheme", c7cVar.k());
        } else {
            edit.remove("nighttheme");
        }
        edit.commit();
    }

    public static int w(int i10, boolean z10, boolean z11) {
        float f10 = 0.14f;
        if (z10 && z11) {
            return q1(0.14f, -1);
        }
        float[] P02 = P0(3);
        Color.colorToHSV(i10, P02);
        if (z10) {
            P02[2] = Math.min(1.0f, P02[2] + 0.14f);
            if (z11) {
                P02[1] = Math.min(1.0f, P02[1] + 0.03f);
            }
        } else {
            float f11 = P02[2];
            if (!z11) {
                f10 = 0.12f;
            }
            P02[2] = Math.max(0.0f, f11 - f10);
            if (z11) {
                float f12 = P02[1];
                if (f12 > 0.02f) {
                    P02[1] = Math.min(1.0f, f12 + 0.04f);
                }
            }
        }
        return Color.HSVToColor(Color.alpha(i10), P02);
    }

    public static int w0(android.util.SparseIntArray r7, int r8, boolean[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.w0(android.util.SparseIntArray, int, boolean[]):int");
    }

    public static void w1(defpackage.c7c r16, boolean r17, boolean r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.w1(c7c, boolean, boolean, boolean):void");
    }

    public static void x() {
        if (o != 2) {
            if (k) {
                k = false;
                cn.r(m);
            }
            if (j) {
                j = false;
                cn.r(l);
            }
            if (g) {
                h = 1.0f;
                e.unregisterListener(qm, f);
                g = false;
                if (e41.a) {
                    rk4.b("light sensor unregistered");
                }
            }
        }
    }

    public static Integer x0(int i10, z6c z6cVar) {
        int i11;
        if (!h1(z6cVar) || i10 < 0 || i10 >= (i11 = Z4)) {
            return null;
        }
        if (um == null) {
            um = new int[i11];
            p1(2, Ga, dc, Yb, Cb, Db);
            p1(1, z6, Wd, Xd);
            p1(1, s6, Yd, Zd, id, jd);
            p1(1, c6, sd);
            p1(1, Ha, ub, vb, wb, xb, yb, zb);
            p1(1, Ja, Lb, Mb);
            p1(1, Ka, Nb, Ob, Pb, Qb);
            p1(1, Va, Gb, Hb, Ib, Jb, Kb, Kc, Sb, Tb, ec, qc, Ac, Eb, Fb, Ed, Rb, Zb, ac);
            p1(1, Wa, yc, zc, Bc, kc, nc);
            p1(1, Xa, Ab, Bb, Cc, bc, cc);
            p1(2, Ya, rc, sc, vc, wc, fc, gc);
            p1(2, Za, hc, jc, lc, mc, oc, pc, tc, uc, bl, kl);
            p1(2, ab, dl, fl);
            p1(1, Oa, de, ee);
            p1(1, Pa, le);
            p1(1, Qa, je, ke);
            p1(1, Ra, lk);
            p1(1, Sa, Dc);
            p1(1, za, xd, Cd, Id, Md);
        }
        int i12 = um[i10];
        if (i12 == 0) {
            return null;
        }
        int i13 = 65535 & i12;
        int i14 = i12 >> 16;
        if (i14 != 2) {
            if (i14 != 3) {
                return Integer.valueOf(u0(i13, z6cVar));
            }
            return Integer.valueOf(mr2.l(u0(i13, z6cVar), u0(oa, z6cVar)));
        }
        return Integer.valueOf(mr2.l(u0(i13, z6cVar), y0(z6cVar)));
    }

    public static void x1(boolean z10, boolean z11) {
        String str;
        boolean z12;
        ArrayList arrayList;
        Integer num;
        JSONObject jSONObject;
        int i10 = 0;
        SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
        if (z10) {
            JSONArray jSONArray = new JSONArray();
            int i11 = 0;
            while (true) {
                ArrayList arrayList2 = G;
                if (i11 >= arrayList2.size()) {
                    break;
                }
                c7c c7cVar = (c7c) arrayList2.get(i11);
                c7cVar.getClass();
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("name", c7cVar.a);
                    jSONObject.put("path", c7cVar.b);
                    jSONObject.put("account", c7cVar.I);
                    TLRPC.TL_theme tL_theme = c7cVar.J;
                    if (tL_theme != null) {
                        SerializedData serializedData = new SerializedData(tL_theme.getObjectSize());
                        c7cVar.J.serializeToStream(serializedData);
                        jSONObject.put("info", Utilities.f(serializedData.toByteArray()));
                    }
                    jSONObject.put("loaded", c7cVar.K);
                } catch (Exception e10) {
                    rk4.g(e10, true);
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    jSONArray.put(jSONObject);
                }
                i11++;
            }
            edit.putString("themes2", jSONArray.toString());
        }
        for (int i12 = 0; i12 < 4; i12++) {
            StringBuilder sb2 = new StringBuilder("2remoteThemesHash");
            Object obj = "";
            if (i12 == 0) {
                num = "";
            } else {
                num = Integer.valueOf(i12);
            }
            sb2.append(num);
            edit.putLong(sb2.toString(), E[i12]);
            StringBuilder sb3 = new StringBuilder("lastLoadingThemesTime");
            if (i12 != 0) {
                obj = Integer.valueOf(i12);
            }
            sb3.append(obj);
            edit.putInt(sb3.toString(), D[i12]);
        }
        edit.putInt("lastLoadingCurrentThemeTime", B);
        edit.commit();
        if (z10) {
            while (i10 < 5) {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3) {
                                str = "Night";
                            } else {
                                str = "Day";
                            }
                        } else {
                            str = "Arctic Blue";
                        }
                    } else {
                        str = "Dark Blue";
                    }
                } else {
                    str = "Blue";
                }
                c7c c7cVar2 = (c7c) H.get(str);
                if (c7cVar2 != null && (arrayList = c7cVar2.f0) != null && !arrayList.isEmpty()) {
                    z12 = z11;
                    y1(c7cVar2, true, false, false, false, z12);
                } else {
                    z12 = z11;
                }
                i10++;
                z11 = z12;
            }
        }
    }

    public static int y(c7c c7cVar, int i10, int i11) {
        int i12;
        if (i10 != 0 && (i12 = c7cVar.b0) != 0 && i10 != i12 && (!c7cVar.W || c7cVar.c0 != n)) {
            float[] P02 = P0(3);
            float[] P03 = P0(4);
            Color.colorToHSV(c7cVar.b0, P02);
            Color.colorToHSV(i10, P03);
            return A(P02, P03, i11, c7cVar.o(), i11);
        }
        return i11;
    }

    public static int y0(z6c z6cVar) {
        return mr2.l(u0(Fa, z6cVar), u0(oa, z6cVar));
    }

    public static void y1(c7c c7cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15;
        if (z10) {
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            if (!z12) {
                int size = c7cVar.f0.size();
                int max = Math.max(0, size - c7cVar.a0);
                SerializedData serializedData = new SerializedData(((max << 4) + 2) << 2);
                serializedData.writeInt32(9);
                serializedData.writeInt32(max);
                for (int i10 = 0; i10 < size; i10++) {
                    b7c b7cVar = (b7c) c7cVar.f0.get(i10);
                    int i11 = b7cVar.a;
                    if (i11 >= 100) {
                        serializedData.writeInt32(i11);
                        serializedData.writeInt32(b7cVar.c);
                        serializedData.writeInt32(b7cVar.d);
                        serializedData.writeInt32(b7cVar.e);
                        serializedData.writeInt32(b7cVar.f);
                        serializedData.writeInt32(b7cVar.g);
                        serializedData.writeInt32(b7cVar.h);
                        serializedData.writeBool(b7cVar.i);
                        serializedData.writeInt64(b7cVar.j);
                        serializedData.writeInt64(b7cVar.k);
                        serializedData.writeInt64(b7cVar.l);
                        serializedData.writeInt64(b7cVar.m);
                        serializedData.writeInt32(b7cVar.n);
                        serializedData.writeInt64(0L);
                        serializedData.writeDouble(b7cVar.p);
                        serializedData.writeBool(b7cVar.q);
                        serializedData.writeString(b7cVar.o);
                        if (b7cVar.r != null) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        serializedData.writeBool(z15);
                        if (b7cVar.r != null) {
                            serializedData.writeInt32(b7cVar.t);
                            b7cVar.r.serializeToStream(serializedData);
                        }
                    }
                }
                edit.putString("accents_" + c7cVar.d, Base64.encodeToString(serializedData.toByteArray(), 3));
                if (!z14) {
                    v28.e().k(v28.z4, new Object[0]);
                }
                if (z13) {
                    cq7.w1(yuc.w0).P4(c7cVar, c7cVar.i(false));
                }
            }
            edit.putInt("accent_current_" + c7cVar.d, c7cVar.c0);
            edit.commit();
        } else {
            if (c7cVar.d0 != -1) {
                if (z11) {
                    b7c b7cVar2 = (b7c) c7cVar.e0.get(c7cVar.c0);
                    c7cVar.e0.remove(b7cVar2.a);
                    c7cVar.f0.remove(b7cVar2);
                    TLRPC.TL_theme tL_theme = b7cVar2.r;
                    if (tL_theme != null) {
                        c7cVar.g0.remove(tL_theme.id);
                    }
                }
                c7cVar.c0 = c7cVar.d0;
                b7c i12 = c7cVar.i(false);
                if (i12 != null) {
                    c7cVar.m0 = i12.y;
                } else {
                    c7cVar.m0 = null;
                }
            }
            if (I == c7cVar) {
                s1(false, false);
            }
        }
        c7cVar.d0 = -1;
    }

    public static int z(boolean z10, int i10, int i11, int i12, int i13) {
        float[] P02 = P0(3);
        float[] P03 = P0(4);
        Color.colorToHSV(i10, P02);
        Color.colorToHSV(i11, P03);
        return A(P02, P03, i12, z10, i13);
    }

    public static android.graphics.drawable.Drawable z0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.z0():android.graphics.drawable.Drawable");
    }

    public static void z1(int i10, int i11, boolean z10) {
        int i12 = m8;
        int i13 = U6;
        int i14 = Be;
        int i15 = Ae;
        int i16 = ze;
        int i17 = ye;
        if (i10 == i17 || i10 == i16 || i10 == i15 || i10 == i14 || i10 == X5 || i10 == i13 || i10 == i12 || i10 == G8) {
            i11 |= -16777216;
        }
        SparseIntArray sparseIntArray = dm;
        if (z10) {
            sparseIntArray.delete(i10);
        } else {
            sparseIntArray.put(i10, i11);
        }
        if (i10 == sd) {
            g(b0);
        } else if (i10 != Wc && i10 != Xc) {
            if (i10 != i17 && i10 != i16 && i10 != i15 && i10 != i14 && i10 != Ce) {
                int i18 = v28.A4;
                if (i10 == i12) {
                    v28.e().k(i18, new Object[0]);
                    return;
                } else if (i10 == i13 && Build.VERSION.SDK_INT >= 26) {
                    v28.e().k(i18, new Object[0]);
                    return;
                } else {
                    return;
                }
            }
            t1(true);
        } else {
            h();
        }
    }
}
