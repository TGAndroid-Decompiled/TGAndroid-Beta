package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.ui.l;
public final class lx3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public lx3(kke kkeVar) {
        this.a = (byte) 1;
        this.c = kkeVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        fj6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((kke) this.c).k0 != null) {
            if (((String) this.b) != null && !zn9.k0().contains((String) this.b)) {
                z = true;
                findItem.setVisible(z);
            }
            Pattern pattern = e66.a;
        }
        z = false;
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        dc7 dc7Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((ox3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                kke kkeVar = (kke) obj;
                vib vibVar = kkeVar.m0;
                if (kkeVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (kkeVar.w() && kkeVar.a()) {
                            if (!kkeVar.B()) {
                                CharSequence q = kkeVar.q();
                                if (q != null) {
                                    nm.g(q);
                                }
                            }
                            kkeVar.t();
                            kkeVar.e(true);
                            v3i v3iVar = kkeVar.D;
                            if (v3iVar != null) {
                                v3iVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!kkeVar.I() && (r = kkeVar.r(kkeVar.W, false)) != null) {
                            kkeVar.u = 0;
                            kkeVar.v = r.length();
                            kkeVar.t();
                            kkeVar.v();
                            nm.r(vibVar);
                            nm.h3(vibVar);
                        }
                    } else if (itemId == 3) {
                        if (kkeVar.k0 != null) {
                            String language = fj6.D0().y.getLanguage();
                            iu iuVar = kkeVar.k0;
                            CharSequence q2 = kkeVar.q();
                            vib vibVar2 = new vib(this, (byte) 18);
                            l lVar = iuVar.a;
                            h2f.R0(lVar.P, lVar.Q, (String) this.b, language, q2, null, vibVar2);
                        }
                        kkeVar.t();
                    } else if (itemId == 2131296504) {
                        if (kkeVar.w()) {
                            fke fkeVar = kkeVar.W;
                            if (fkeVar instanceof pd2) {
                                dc7Var = ((pd2) fkeVar).getMessageObject();
                            } else {
                                dc7Var = null;
                            }
                            if (dc7Var != null && kkeVar.q() != null) {
                                kkeVar.H(kkeVar.u, kkeVar.v, dc7Var);
                                kkeVar.e(true);
                            }
                        }
                        kkeVar.t();
                    } else if (itemId == 16908320) {
                        kkeVar.C();
                        kkeVar.t();
                    } else if (itemId == 16908322) {
                        kkeVar.G();
                        kkeVar.t();
                    } else {
                        kkeVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((ox3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, fj6.M0(2131745971, null));
                menu.add(0, 3, 2, fj6.M0(2131743371, null));
                menu.add(0, 16908320, 3, 17039363);
                menu.add(0, 16908322, 4, 17039371);
                menu.add(0, 16908319, 5, 17039373);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((ox3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        kke kkeVar;
        fke fkeVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((kke) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((kke) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (fkeVar = (kkeVar = (kke) this.c).W) != null) {
                    CharSequence r = kkeVar.r(fkeVar, false);
                    if (!((kke) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((kke) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        kke kkeVar2 = (kke) this.c;
                        if (!kkeVar2.Z && (kkeVar2.u > 0 || kkeVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((kke) this.c) instanceof tr9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    kke kkeVar3 = (kke) this.c;
                    if (kkeVar3 instanceof tr9) {
                        try {
                            jke jkeVar = kkeVar3.C;
                            if (jkeVar != null) {
                                context = jkeVar.getContext();
                            } else {
                                context = a.b;
                            }
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                kke kkeVar4 = (kke) this.c;
                if (kkeVar4.k0 != null) {
                    Pattern pattern = e66.a;
                    if (kkeVar4.q() != null) {
                        e66.b(((kke) this.c).q().toString(), new wje(this, menu), new wje(this, menu), false);
                        return true;
                    }
                }
                this.b = null;
                b(menu);
                return true;
        }
    }

    public lx3(ox3 ox3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = ox3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
