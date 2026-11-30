package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class tdd extends Fragment implements l56 {
    public static final WeakHashMap b = new WeakHashMap();
    public final zh8 a = new zh8();

    @Override
    public final void a(String str, h56 h56Var) {
        this.a.a(str, h56Var);
    }

    @Override
    public final h56 b(Class cls, String str) {
        return (h56) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (h56 h56Var : ((Map) this.a.b).values()) {
            h56Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (h56 h56Var : ((Map) this.a.b).values()) {
            h56Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 5;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 3;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 2;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 4;
        for (h56 h56Var : ((Map) zh8Var.b).values()) {
            h56Var.onStop();
        }
    }
}
